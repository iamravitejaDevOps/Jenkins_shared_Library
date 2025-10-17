def call(String ProjectName, String ImageTag, String DockerHubUser){
  withCredentials([string(credentialsId: 'docker-cred', variable: 'DOCKER_PAT')]) {
    sh "docker login -u ${dockerHubUser} -p ${DOCKER_PAT}"
}
 sh 'docker push ${DockerHubUser}/${ProjectName}:${ImageTag}'
}