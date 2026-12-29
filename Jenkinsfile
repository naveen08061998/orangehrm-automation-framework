pipeline {

    agent any
    
     parameters {
        choice(
            name: 'browser',
            choices: ['chrome', 'firefox'],
            description: 'Select browser for test execution'
        )
        }

    stages {

        stage('Checkout') {
			steps {
                echo 'Checking out OrangeHRM automation project'
            }
        }
        
           stage('Execute Tests') {
            steps {
                echo "Executing tests on ${params.browser}"

                bat "mvn clean test -Dbrowser=${params.browser}"
            }
        }
        

    }
}