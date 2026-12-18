# Java GitHub Actions Demo

A small Java 17 + Maven project with JUnit 5 tests and a GitHub Actions workflow
that builds the project, runs the tests, runs the app, and uploads the reports and JAR.

## Run locally
```bash
mvn verify
java -jar target/java-actions-demo-1.0.0.jar
```

## Use with GitHub Actions
```bash
git init
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin https://github.com/<your-username>/java-actions-demo.git
git push -u origin main
```
Then open the **Actions** tab in your repo to see the workflow run.
