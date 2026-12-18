// Jenkinsfile : la liste des étapes que Jenkins exécute quand il construit ce dépôt.
// Utilisé par un job de type « Pipeline » réglé sur « Pipeline script from SCM ».
// Jenkins tourne ici sur Windows : les commandes passent donc par « bat » (et non « sh »).
pipeline {
    agent any

    stages {
        stage('Construire et tester') {
            steps {
                // clean : efface l'ancien résultat ; package : compile, lance les tests, fabrique le .jar
                bat 'mvnw.cmd -B clean package'
            }
        }
        stage('Lancer le programme') {
            steps {
                bat 'java -jar target\\demo-maven-distant-1.0.0-SNAPSHOT.jar'
            }
        }
    }

    post {
        always {
            // Résultats des tests, visibles dans Jenkins (même si un test échoue)
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
        }
        success {
            // Le .jar produit, téléchargeable depuis la page du build
            archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
        }
    }
}
