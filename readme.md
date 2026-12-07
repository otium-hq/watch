# Watch ⌚

![](https://img.shields.io/gitlab/pipeline-status/otium-hq/watch?branch=main&logo=gitlab)
![](https://gitlab.com/otium-hq/watch/badges/main/coverage.svg)
![](https://img.shields.io/badge/2.4.21-gray?logo=kotlin)
![](https://img.shields.io/badge/API_37-gray?logo=android)

## 📖 About

The Galaxy Watch app: the OTIUM watch face and sensor capture through the Samsung Health Sensor SDK. The watch turns raw PPG into heart rate and HRV itself, then posts batches of derived readings straight to Open Wearables for the body agent; raw samples never leave the watch. See the [system](../otium/readme.md).

## Diagrams

```plantuml
rectangle galaxy_watch #line.dashed {
    rectangle watch_face
    rectangle sensor_capture
    rectangle derive
    queue batch
}
rectangle open_wearables

sensor_capture -r- derive
derive -r- batch
batch -r- open_wearables: https
```
> sensors: PPG, accelerometer <br>
> derived: heart rate, HRV

### Upload

```plantuml
participant sensor_capture
participant derive
queue batch
participant open_wearables

loop while worn
    sensor_capture -> derive: raw PPG
    derive -> batch: heart rate, HRV
end
batch -> open_wearables: POST /api/v1/sdk/users/{id}/sync
open_wearables --> batch: 202
batch -> batch: clear
```
