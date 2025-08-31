# DocViewer
android DocViewer qo\'llab quvatlaydi word excel ppt pdf txt rasm in sdcard & uri & assets & url

### Rendering
# Screenshot
<img src="https://github.com/MuhammadjonSafarov/super_wps_office/assets/screens/1.jpg" width = "275" height = "569"  /><br>
<img src="https://github.com/MuhammadjonSafarov/super_wps_office/assets/screens/2.jpg" width = "275" height = "569"  /><br>
<img src="https://github.com/MuhammadjonSafarov/super_wps_office/assets/screens/3.jpg" width = "275" height = "569"  /><br>
### Usage
- Qadam 1. JitPack omborini qurish yoki sozlash faylingizga qo\'shing

```
build file:
allprojects {
    repositories {
        ...
     maven { url "https://jitpack.io" }
    }
}

yoki sozlash fayli:
dependencyResolutionManagement {
    repositories {
        ...
        maven { url "https://jitpack.io" }
    }
}
```
- Qadam 2. dependency ni qo\'shing

```
dependencies {
    implementation 'com.github.Victor2018:DocViewer:latestVersion'
}
```

- Step 3.  set layoutManager for recyclerView by kotlin
```kotlin
DocViewerActivity.launchDocViewer(this,docSourceType,path)

```

# Dasturchilarga e'tibor qarating：
- Pochta： victor423099@gmail.com
- Sina Weibo
- ![image](https://github.com/Victor2018/AppUpdateLib/raw/master/SrceenShot/sina_weibo.jpg)

### 感谢
https://github.com/vantinh689/AllDocumentViewerNew

## License

Copyright (c) 2023 Victor

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
