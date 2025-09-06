-- Habilitar estos script para cuando se usa base de datos en memoria

DROP TABLE IF EXISTS note;

CREATE TABLE note (
  id_note int NOT NULL AUTO_INCREMENT,
  content varchar(255) NOT NULL,
  title varchar(255) NOT NULL,
  creation_date date NOT NULL,
  PRIMARY KEY (id_note)
);

-- CREATE TABLE PUBLIC.NOTE (
--      ID_NOTE IDENTITY NOT NULL,
--      TITLE VARCHAR(50) NOT NULL,
--      CONTENT VARCHAR(200) NOT NULL,
--      CREATION_DATE DATE NOT NULL,
--      PRIMARY KEY (ID_NOTE)
-- );


-- INSERT INTO PUBLIC.NOTE (TITLE, CONTENT, CREATION_DATE) VALUES
--          ('Compra', 'Comprar leche, huevos y pan en la tienda.', CURRENT_DATE),
--          ('Ideas', 'Pensar en nuevas funcionalidades para la app.', CURRENT_DATE),
--          ('Reunión', 'Reunión con el equipo de desarrollo el lunes a las 10 a.m.', CURRENT_DATE),
--          ('Estudio', 'Revisar patrones de diseño en Java esta semana.', CURRENT_DATE),
--          ('Blog', 'Escribir nuevo post sobre despliegue en EC2.', CURRENT_DATE);