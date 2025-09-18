package com.jesustics.plantilla.repository;

import com.jesustics.plantilla.dto.dto.PromedioPorAspectoDTO;
import com.jesustics.plantilla.model.RespuestaAlumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface RespuestaAlumnoRepository extends JpaRepository<RespuestaAlumno, Long> {
//    Optional<RespuestaAlumno> findById(Long id);

    // 1️⃣ Total materias por docente
    @Query(value = """
        SELECT COUNT(DISTINCT g.nombre)
        FROM tbl_grupo g WHERE g.docente_id = :docenteId
        """, nativeQuery = true)
    Integer getTotalMateriasByDocente(@Param("docenteId") Long docenteId);


    // 2️⃣ Total encuestas contestadas (grupos con encuestas completas por docente)
    @Query(value = """
        SELECT FLOOR(
        COUNT(*) / (
        SELECT COUNT(*) FROM tbl_pregunta
        )
        ) AS formularios_contestados
        FROM tbl_respuesta_alumno r
        JOIN tbl_grupo g ON g.id = r.grupo_id
        WHERE g.docente_id = :docenteId;
        """, nativeQuery = true)
    Integer getTotalEncuestasContestadasByDocente(@Param("docenteId") Long docenteId);

//    // 2️⃣ Total encuestas contestadas (grupos con encuestas completas por docente)
//    @Query(value = """
//        SELECT COUNT(DISTINCT r.grupo_materia_docente_id)
//        FROM tbl_respuesta_alumno r
//        JOIN tbl_grupo_materia_docente gmd ON gmd.id = r.grupo_materia_docente_id
//        WHERE gmd.docente_id = :docenteId
//        """, nativeQuery = true)
//    Integer getTotalEncuestasContestadasByDocente(@Param("docenteId") Long docenteId);


    // 3️⃣ Promedio general de todas las respuestas del docente
    @Query(value = """
        SELECT AVG(o.valor)
        FROM tbl_respuesta_alumno r
        JOIN tbl_grupo g ON g.id = r.grupo_id
        JOIN tbl_opcion_respuesta o ON o.id = r.opcion_respuesta_id
        WHERE g.docente_id = :docenteId
        """, nativeQuery = true)
    Double getPromedioGeneralByDocente(@Param("docenteId") Long docenteId);

    // 3️⃣ Promedio general de todas las respuestas del docente
//    @Query(value = """
//        SELECT AVG(o.valor)
//        FROM tbl_respuesta_alumno r
//        JOIN tbl_grupo_materia_docente gmd ON gmd.id = r.grupo_materia_docente_id
//        JOIN tbl_opcion_respuesta o ON o.id = r.opcion_respuesta_id
//        WHERE gmd.docente_id = :docenteId
//        """, nativeQuery = true)
//    Double getPromedioGeneralByDocente(@Param("docenteId") Long docenteId);


    // 4️⃣ Promedio por grupo y materia → lista (lo vamos a mapear a DTO MateriaYPromedioResponse)
    @Query(value = """
            SELECT 
                g.id AS grupoId,
                g.nombre AS grupoNombre,
                g.materia_id AS materiaId,
                m.nombre AS materiaNombre,
                AVG(o.valor) AS promedio
            FROM tbl_respuesta_alumno r
            JOIN tbl_grupo g ON g.id = r.grupo_id
            JOIN tbl_materia m ON m.id = g.materia_id
            JOIN tbl_opcion_respuesta o ON o.id = r.opcion_respuesta_id
            WHERE g.docente_id = :docenteId
            GROUP BY g.id, g.nombre, g.materia_id, m.nombre
            """, nativeQuery = true)
    List<Object[]> getPromedioPorGrupoAndMateria(@Param("docenteId") Long docenteId);

    // 4️⃣ Promedio por grupo y materia → lista (lo vamos a mapear a DTO MateriaYPromedioResponse)
//    @Query(value = """
//            SELECT
//                gmd.grupo_id AS grupoId,
//                g.nombre AS grupoNombre,
//                gmd.materia_id AS materiaId,
//                m.nombre AS materiaNombre,
//                AVG(o.valor) AS promedio
//            FROM tbl_respuesta_alumno r
//            JOIN tbl_grupo_materia_docente gmd ON gmd.id = r.grupo_materia_docente_id
//            JOIN tbl_grupo g ON g.id = gmd.grupo_id
//            JOIN tbl_materia m ON m.id = gmd.materia_id
//            JOIN tbl_opcion_respuesta o ON o.id = r.opcion_respuesta_id
//            WHERE gmd.docente_id = :docenteId
//            GROUP BY gmd.grupo_id, g.nombre, gmd.materia_id, m.nombre
//            """, nativeQuery = true)
//    List<Object[]> getPromedioPorGrupoAndMateria(@Param("docenteId") Long docenteId);

    @Query(value = """
        SELECT FLOOR(
        COUNT(*) / (SELECT COUNT(*)
        FROM tbl_pregunta)
        ) AS formularios_contestados
        FROM tbl_respuesta_alumno r
        JOIN tbl_grupo g ON g.id = r.grupo_id
        WHERE r.grupo_id = :grupoId;
        """, nativeQuery = true)
    Integer getTotalEncuestasContestadasByGrupo(@Param("grupoId") Long grupoId);

    @Query(value = """
    SELECT
    ae.id AS aspecto_id,
    ae.nombre AS aspecto_nombre,
    AVG(o.valor) AS promedio
    FROM tbl_respuesta_alumno r
    JOIN tbl_grupo g ON g.id = r.grupo_id
    JOIN tbl_opcion_respuesta o ON o.id = r.opcion_respuesta_id
    JOIN tbl_pregunta p ON p.id = r.pregunta_id
    JOIN tbl_aspecto_evaluado ae ON ae.id = p.aspecto_id
    WHERE g.docente_id = :docenteId
    GROUP BY ae.id, ae.nombre
    ORDER BY ae.id;
    """, nativeQuery = true)
    List<Object[]> getPromedioPorAspectoByDocente(@Param("docenteId") Long docenteId);
}
