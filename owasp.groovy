def call(){
  dependencyCheck additionalArguments: '--scan ./', odcInstallation: 'OWASP'
  dependencyCheckPublisher pattern: '**/dependency-check-report.xml'

  publishHTML(target: [
        allowMissing: false,
        alwaysLinkToLastBuild: true,
        keepAll: true,
        reportDir: 'dependency-check-report',          // folder where HTML is generated
        reportFiles: 'dependency-check-report.html',   // HTML report filename
        reportName: 'Dependency Check HTML Report'
    ])
}