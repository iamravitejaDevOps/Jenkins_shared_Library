def call(String scannername, String ProjectName, String ProjectKey){
  withSonarQubeEnv("$scannername"){
    sh '''$SONAR_HOME/bin/sonar-scanner -DSonar.ProjectName=${ProjectName} -DSonar.ProjectKey=${ProjectKey}'''
  }
}