CREATE TABLE WORKER (
                        ID INT AUTO_INCREMENT PRIMARY KEY,
                        NAME VARCHAR(1000) NOT NULL,
                        BIRTHDAY DATE NOT NULL,
                        LEVEL_NAME VARCHAR(10) NOT NULL, -- змінив LEVEL на LEVEL_NAME
                        SALARY INT NOT NULL CHECK (SALARY BETWEEN 100 AND 100000),
                        CHECK (LENGTH(NAME) >= 2)
);

CREATE TABLE CLIENT (
                        ID INT AUTO_INCREMENT PRIMARY KEY,
                        NAME VARCHAR(1000) NOT NULL,
                        CHECK (LENGTH(NAME) >= 2)
);

CREATE TABLE PROJECT (
                         ID INT AUTO_INCREMENT PRIMARY KEY,
                         CLIENT_ID INT,
                         START_DATE DATE,
                         FINISH_DATE DATE,
                         FOREIGN KEY (CLIENT_ID) REFERENCES CLIENT(ID)
);

CREATE TABLE PROJECT_WORKER (
                                PROJECT_ID INT,
                                WORKER_ID INT,
                                PRIMARY KEY (PROJECT_ID, WORKER_ID),
                                FOREIGN KEY (PROJECT_ID) REFERENCES PROJECT(ID),
                                FOREIGN KEY (WORKER_ID) REFERENCES WORKER(ID)
);
