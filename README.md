This is an app that tracks cards, bundles, and customers.
It was created in 5.5 hours in the Ontario Skills Coding Competition
The CSV files are desgined to mimic SQLite3 functions and persistence.


Compile:

mvn clean package -DskipTests

To run the app, run

java -jar target/SkillsOntario-1.0-SNAPSHOT.jar

To build Docker image, run:

docker build -t skills-ontario .

Then run:

docker run skills-ontario