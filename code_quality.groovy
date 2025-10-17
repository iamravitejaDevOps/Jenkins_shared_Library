def call(){
  timeou(time: 1, unit: "MINUTES"){
    waitForQualityGate abortPipeline: false
  }
}