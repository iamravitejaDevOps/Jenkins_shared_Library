def call(String ProjectName,String DockerHubUser, String ImageTag){
  sh "trivy image --format table -o ${ProjectName}-${ImageTag}-report.html ${DockerHubUser}/${ProjectName}:${ImageTag}"
}