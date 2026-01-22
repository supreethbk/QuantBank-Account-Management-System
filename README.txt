BANK MANAGEMENT SYSTEM (Java + JDBC + MySQL)
Architecture: DTO + DAO + DAO Implementation + Main

FILES:
- src/BankDTO.java
- src/BankDAO.java
- src/BankDAOImp.java
- src/Main.java
- database.sql

SETUP:
1) Install MySQL Server and start MySQL80 service
2) Run database.sql in MySQL Workbench / mysql CLI
3) Download mysql-connector-j-8.0.33.jar and put into lib/
4) Update PASSWORD in src/BankDAOImp.java
5) Compile & Run

RUN (Windows CMD):
cd BankProject_DTO_DAO
javac -cp ".;lib\mysql-connector-j-8.0.33.jar" src\*.java
java -cp ".;lib\mysql-connector-j-8.0.33.jar;src" Main

NOTE:
The ZIP does not include mysql-connector-j jar (license).
