# Watch ⌚

![](https://img.shields.io/gitlab/pipeline-status/otium-hq/watch?branch=main&logo=gitlab)
![](https://gitlab.com/otium-hq/watch/badges/main/coverage.svg)
![](https://img.shields.io/badge/2.4.21-gray?logo=kotlin)
![](https://img.shields.io/badge/API_37-gray?logo=android)

## 📖 About

The Galaxy Watch app: the OTIUM watch face and sensor capture through the Samsung Health Sensor SDK, batched and posted straight to wger for the body agent. See the [system](../otium/readme.md).

## Diagrams

```plantuml
rectangle galaxy_watch #line.dashed {
    rectangle watch_face
    rectangle sensor_capture
    queue batch
}
rectangle wger

sensor_capture -r- batch
batch -r- wger: https
```
> sensors: heart rate + IBI, accelerometer, PPG

### Upload

```plantuml
participant sensor_capture
queue batch
participant wger

loop while worn
    sensor_capture -> batch: readings
end
batch -> wger: POST batch
wger --> batch: 201
batch -> batch: clear
```
