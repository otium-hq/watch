# Watch ⌚

![](https://img.shields.io/gitlab/pipeline-status/otium-hq/watch?branch=main&logo=gitlab)
![](https://gitlab.com/otium-hq/watch/badges/main/coverage.svg)
![](https://img.shields.io/badge/2.4.21-gray?logo=kotlin)
![](https://img.shields.io/badge/API_37-gray?logo=android)

## 📖 About
<!--confirm these arel the metrics the watch provides-->
The Galaxy Watch app: the OTIUM watch face and sensor capture through the Samsung Health Sensor SDK. The watch turns raw sensor data into heart rate, HRV, and the reps and sets of a lift itself, then posts batches straight to wger for the body agent; raw samples never leave the watch. See the [system](../otium/readme.md).

## Demo

The `local` debug build is a demo that runs on a Pixel phone or watch without the Galaxy Watch: `DemoSensorSource` synthesizes a PPG-derived heart rate and HRV on each tap. It does not upload anything.

```sh
ANDROID_HOME=$HOME/Android/Sdk ./gradlew assembleLocalDebug
adb install -r app/build/outputs/apk/local/debug/app-local-debug.apk
```

`SensorSource` is the capture seam: the Samsung Health Sensor SDK on the watch, `DemoSensorSource` in the demo.

## Diagrams

```mermaid
flowchart LR
    subgraph galaxy_watch
        watch_face
        sensor_capture
        derive
        batch
    end

    sensor_capture --> derive
    derive --> batch
    batch -- https --> wger
```
> sensors: PPG and accelerometer (Samsung SDK), gyroscope (Wear OS) <br>
> derived: heart rate, HRV, reps and sets (the plan from wger says which lift)

### Upload

```mermaid
sequenceDiagram
    participant sensor_capture
    participant derive
    participant batch
    participant wger

    loop while worn
        sensor_capture ->> derive: raw PPG, accelerometer, gyroscope
        derive ->> batch: heart rate, HRV, reps and sets
    end
    batch ->> wger: POST /api/v2/measurement/ingest/ {items}
    Note left of batch: trigger: session end,<br>hourly tick or charger
    wger -->> batch: 200
    batch ->> batch: clear
    Note right of batch: on failure: keep batch,<br>retry on next trigger
```
