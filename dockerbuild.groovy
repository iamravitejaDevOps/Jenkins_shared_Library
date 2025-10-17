def call(String ProjectName,String DockerHubUser, String ImageTag){
  sh "docker build -t ${DockerHubuser}/${ProjectName}:${ImageTag} ."
}