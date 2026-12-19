# Watch ⌚

![](https://img.shields.io/gitlab/pipeline-status/otium-hq/watch?branch=main&logo=gitlab)
![](https://gitlab.com/otium-hq/watch/badges/main/coverage.svg)
![](https://img.shields.io/badge/2.4.21-gray?logo=kotlin)
![](https://img.shields.io/badge/API_37-gray?logo=android)

## 📖 About

The Galaxy Watch app: the OTIUM watch face and sensor capture through the Samsung Health Sensor SDK. The watch turns raw PPG into heart rate and HRV itself, then posts batches of derived readings straight to wger for the body agent; raw samples never leave the watch. See the [system](../otium/readme.md).

## Demo

The `local` debug build is a demo that runs on a Pixel phone or watch without the Galaxy Watch: `DemoSensorSource` synthesizes a PPG-derived heart rate and HRV on each tap. It does not upload anything.

```sh
ANDROID_HOME=$HOME/Android/Sdk ./gradlew assembleLocalDebug
adb install -r app/build/outputs/apk/local/debug/app-local-debug.apk
```

### Samsung Health Sensor SDK seam

`SensorSource` (`app/src/main/kotlin/run/otium/watch/SensorSource.kt`) is the capture seam. The demo injects `DemoSensorSource` in `MainActivity`; when the Galaxy Watch arrives, implement `SensorSource` using the Samsung Health Sensor SDK's PPG measurement, add the SDK dependency and sensor permissions, and pass that source to `AppViewModel` instead. The screen and view model stay unchanged.

## Diagrams

```plantuml
rectangle galaxy_watch #line.dashed {
    rectangle watch_face
    rectangle sensor_capture
    rectangle derive
    queue batch
}
rectangle wger

sensor_capture -r- derive
derive -r- batch
batch -r- wger: https
```
> sensors: PPG, accelerometer <br>
> derived: heart rate, HRV

### Upload

```plantuml
participant sensor_capture
participant derive
queue batch
participant wger

loop while worn
    sensor_capture -> derive: raw PPG
    derive -> batch: heart rate, HRV
end
batch -> wger: POST /api/v2/ingest/ {items}
note left of batch
  trigger: session end,
  hourly tick or charger
end note
wger --> batch: 200
batch -> batch: clear
note right of batch
  on failure: keep batch,
  retry on next trigger
end note
```
