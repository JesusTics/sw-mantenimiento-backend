package com.jesustics.plantilla.service;


import com.jesustics.plantilla.dto.dto.AspectosEvaluadosReporteDTO;
import com.jesustics.plantilla.dto.dto.EvaluacionAlumnoDTO;
import com.jesustics.plantilla.dto.dto.PromedioPorAspectoDTO;
import com.jesustics.plantilla.model.Grupo;
import com.jesustics.plantilla.model.User;
import com.jesustics.plantilla.repository.RespuestaAlumnoRepository;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import net.sf.jasperreports.engine.data.JRBeanArrayDataSource;
import net.sf.jasperreports.engine.util.JRLoader;


import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JasperService {
    private final RespuestaAlumnoRepository respuestaAlumnoRepository;

    public byte[] generateEvaluacionAlumnosReport(List<Grupo> grupos, User docente) {

        try {
            // Cargar y compilar el .jrxml
            InputStream jrxmlStream = new ClassPathResource("reports/EvaluacionPorAlumnos.jrxml").getInputStream();
            JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlStream);


            // Preparar parámetros
            Map<String, Object> params = new HashMap<>();
//            params.put("nombreDocente", "Docente con ID: " + idDocente);
            params.put("nombreDocente", docente.getNombre());
            params.put("periodo", "FEBRERO-JUNIO/2025");

            // Imagen temporal
            params.put("imagenSuperior", "/path/a/tu/logo.png");

            // Obtener los datos → aquí luego podrías consultar tu base con el idDocente
//            List<EvaluacionAlumnoDTO> data2 = List.of(
//                    new EvaluacionAlumnoDTO("Matemáticas", "MAT101", "G1", 30, 25, "83%"),
//                    new EvaluacionAlumnoDTO("Física", "FIS102", "G2", 28, 27, "96%"),
//                    new EvaluacionAlumnoDTO("Física 2", "FIS103", "G2", 28, 27, "96%"),
//                    new EvaluacionAlumnoDTO("Física 3", "FIS104", "G2", 28, 27, "96%"),
//                    new EvaluacionAlumnoDTO("Historia", "HIS201", "G3", 32, 31, "97%")
//            );

            List<EvaluacionAlumnoDTO> data = new ArrayList<>();
            for (Grupo grupo : grupos) {

                int inscritos = grupo.getAlumnosInscritos(); // o grupo.getAlumnosInscritos() si ya es int
                int evaluados = respuestaAlumnoRepository.getTotalEncuestasContestadasByGrupo(grupo.getId());

                double porcentajeGrupo = inscritos > 0 ? (evaluados * 100.0 / inscritos) : 0;

                EvaluacionAlumnoDTO evaluacionAlumnoDTO = new EvaluacionAlumnoDTO(
                        grupo.getMateria().getNombre(),
                        grupo.getMateria().getClave(),
                        grupo.getNombre(),
                        inscritos,
                        evaluados,
                        String.format("%.0f%%", porcentajeGrupo)
                );

                data.add(evaluacionAlumnoDTO);
            }


            List<Object[]> rawResults = respuestaAlumnoRepository.getPromedioPorAspectoByDocente(docente.getId());

            List<PromedioPorAspectoDTO> promedios = rawResults.stream()
                    .map(obj -> new PromedioPorAspectoDTO(
                            ((Number) obj[0]).longValue(),      // aspectoId
                            (String) obj[1],                    // aspectoNombre
                            ((Number) obj[2]).doubleValue()     // promedio
                    ))
                    .toList();


            List<AspectosEvaluadosReporteDTO> dataAspectosEvaluados = promedios.stream()
                    .map(p -> new AspectosEvaluadosReporteDTO(
                            p.getAspectoNombre(),
                            String.format("%.1f", p.getPromedio()),
                            convertirTextoPromedio(p.getPromedio()), // por ejemplo: "Excelente"
                            p.getPromedio(),
                            asignarLetraAspecto(p.getAspectoId()) // A), B), etc.
                    ))
                    .toList();

            // Calcular el promedio general de los aspectos
            double suma = dataAspectosEvaluados.stream().mapToDouble(AspectosEvaluadosReporteDTO::getPromedio).sum();
            double promedioGeneral = suma / dataAspectosEvaluados.size();

            // Mapear el texto del promedio (puedes hacer lógica más elaborada si tienes rangos)
            String promedioTextoGeneral = convertirTextoPromedio(promedioGeneral); // ejemplo estático, puedes personalizar

            // AGREGAR al final la barra de "Promedio General"
            List<AspectosEvaluadosReporteDTO> aspectosConPromedio = new ArrayList<>(dataAspectosEvaluados);
            aspectosConPromedio.add(new AspectosEvaluadosReporteDTO(
                    "Promedio General", // aspectoEvaluado
                    String.format("%.1f", promedioGeneral), // puntajeValor
                    promedioTextoGeneral, // puntajeTexto
                    promedioGeneral, // promedio
                    "PG" // letraAspecto
            ));

            // Calcular totales para la tabla de materias
            int totalInscritos = data.stream().mapToInt(EvaluacionAlumnoDTO::getInscritos).sum();
            int totalEvaluados = data.stream().mapToInt(EvaluacionAlumnoDTO::getEvaluados).sum();
            double porcentajeEvaluados = totalInscritos > 0 ? (totalEvaluados * 100.0 / totalInscritos) : 0;

// Poner los parámetros para los footers de la tabla
            params.put("totalInscritos", String.valueOf(totalInscritos));
            params.put("totalEvaluados", String.valueOf(totalEvaluados));
            params.put("totalPorcentaje", String.format("%.0f%%", porcentajeEvaluados));

            // Pasar datasource para tabla de materias
            JRBeanArrayDataSource dataSource = new JRBeanArrayDataSource(data.toArray());
            params.put("dsEvaluacionAlumnos", dataSource);

            // Pasar datasource para aspectos evaluados (para la tabla)
            JRBeanCollectionDataSource dataSourceAspectosEvaluados = new JRBeanCollectionDataSource(aspectosConPromedio);
            params.put("dsAspectosEvaluados", dataSourceAspectosEvaluados);

            // Pasar lista para el gráfico (la misma lista)
            params.put("aspectosEvaluadosList", aspectosConPromedio);

            // También llenar los parámetros de resumen (te los pide en el .jrxml)
            params.put("puntajeGeneral", String.format("%.1f", promedioGeneral));
            params.put("puntajeTextoGeneral", promedioTextoGeneral);

            // Llenar el reporte
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

            // Exportar a PDF
            return JasperExportManager.exportReportToPdf(jasperPrint);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al generar el reporte Evaluacion Alumnos", e);
        }
    }

    private String convertirTextoPromedio(Double promedio) {
        if (promedio >= 1.8) return "Excelente";
        if (promedio >= 1.6) return "Muy Bien";
        if (promedio >= 1.4) return "Bien";
        return "Regular";
    }

    private String asignarLetraAspecto(Long id) {
        return switch (id.intValue()) {
            case 1 -> "A)";
            case 2 -> "B)";
            case 3 -> "C)";
            case 4 -> "D)";
            default -> "-";
        };
    }
}
