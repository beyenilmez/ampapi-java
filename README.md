# ampapi-java

Java client for the AMP API, based on [p0t4t0sandwich/ampapi](https://github.com/p0t4t0sandwich/ampapi). Requires Java 21 or newer.

## AMP compatibility

Library versions are independent of AMP versions.

| Library release | AMP API specification |
| --- | --- |
| 2.0.0 | 2.8.0.10 |
| 1.0.0 | 2.6.2.0 |

## Usage

Requires Java 21 or newer.

<!-- x-release-please-start-version -->

### Maven

```xml
<dependency>
    <groupId>com.bedirhanyenilmez</groupId>
    <artifactId>ampapi</artifactId>
    <version>2.0.0</version>
</dependency>
```

### Gradle (Groovy DSL)

```groovy
repositories {
    mavenCentral()
}

dependencies {
    implementation 'com.bedirhanyenilmez:ampapi:2.0.0'
}
```

### Gradle (Kotlin DSL)

```kotlin
repositories {
    mavenCentral()
}

dependencies {
    implementation("com.bedirhanyenilmez:ampapi:2.0.0")
}
```

<!-- x-release-please-end -->

## Examples

### CommonAPI Example

```java
import com.github.sviperll.result4j.Result;

import com.bedirhanyenilmez.ampapi.AMPError;
import com.bedirhanyenilmez.ampapi.auth.AuthProvider;
import com.bedirhanyenilmez.ampapi.auth.BasicAuthProvider;
import com.bedirhanyenilmez.ampapi.modules.CommonAPI;
import com.bedirhanyenilmez.ampapi.types.StatusResponse;

public class Main {
    public static void main(String[] args) {
        AuthProvider authProvider =
                BasicAuthProvider.builder()
                        .panelUrl("http://localhost:8080/")
                        .username("admin")
                        .password("myfancypassword123")
                        .token("")
                        .rememberMe(false)
                        .build();

        // If you know the module that the instance is using, specify it instead of CommonAPI
        CommonAPI API = new CommonAPI(authProvider);

        // API call parameters are simply in the same order as shown in the documentation.
        API.Core.SendConsoleMessage("say Hello Everyone, this message was sent from the Java API!");

        Result<StatusResponse, AMPError> result = API.Core.GetStatus();
        if (result.isError()) {
            result.peekError(err -> System.out.println("An error occurred: " + err.toString()));
            return;
        }
        StatusResponse currentStatus = result.discardError().get();
        double CPUUsagePercent = currentStatus.Metrics().get("CPU Usage").Percent();

        System.out.println("Current CPU usage is: " + CPUUsagePercent + "%");
    }
}
```

### Example using the ADS to manage an instance

```java
import com.bedirhanyenilmez.ampapi.AMPAPIException;
import com.bedirhanyenilmez.ampapi.auth.AuthProvider;
import com.bedirhanyenilmez.ampapi.auth.AuthStore;
import com.bedirhanyenilmez.ampapi.auth.RefreshingAuthProvider;
import com.bedirhanyenilmez.ampapi.modules.ADS;
import com.bedirhanyenilmez.ampapi.modules.Minecraft;
import com.bedirhanyenilmez.ampapi.types.IADSInstance;
import com.bedirhanyenilmez.ampapi.types.InstanceSummary;
import com.bedirhanyenilmez.ampapi.types.StatusResponse;

import java.util.List;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        AuthStore authStore = new AuthStore();
        AuthProvider adsAuthProvider =
                RefreshingAuthProvider.builder()
                        .relogInterval(30 * 1000)
                        .panelUrl("http://localhost:8080/")
                        .username("admin")
                        .password("myfancypassword123")
                        .build();
        authStore.add(adsAuthProvider);

        ADS API = new ADS(adsAuthProvider);

        // Get the available instances
        List<IADSInstance> targets = API.ADSModule.GetInstances(false)
                .orOnErrorThrow(AMPAPIException::new);
                // .discardError().orElse(null) or .discardError().get() also work

        // In this example, my Hub server is on the second target
        // If you're running a standalone setup, you can just use targets.get(0)
        IADSInstance target = targets.get(1);

        UUID hub_instance_id = null;

        // Get the available instances
        List<InstanceSummary> instances = target.AvailableInstances();
        for (InstanceSummary instance : instances) {
            // Find the instance named "Hub"
            if (instance.InstanceName().equals("Hub01")) {
                hub_instance_id = instance.InstanceID();
                break;
            }
        }

        // Use the instance ID to get the API for the instance
        AuthProvider hubAuthProvider =
                RefreshingAuthProvider.builder()
                        .relogInterval(30 * 1000)
                        .panelUrl(adsAuthProvider.dataSource() + "ADSModule/Servers/" + hub_instance_id)
                        // .panelUrl(adsAuthProvider.dataSource() + "ADSModule/Servers/" + "Hub01") Would also work
                        .username("admin")
                        .password("myfancypassword123")
                        .build();
        authStore.add(hubAuthProvider, hub_instance_id);

        Minecraft Hub = new Minecraft(authStore.get(hub_instance_id));

        // Get the current CPU usage
        StatusResponse currentStatus = Hub.Core.GetStatus()
                .orOnErrorThrow(AMPAPIException::new);
        double CPUUsagePercent = currentStatus.Metrics().get("CPU Usage").Percent();

        // Send a message to the console
        Hub.Core.SendConsoleMessage("say Current CPU usage is: " + CPUUsagePercent + "%");
    }
}
```

### CommonAPI Example, handling the sessionId and rememberMeToken manually (not recommended)

```java
import com.bedirhanyenilmez.ampapi.AMPAPIException;
import com.bedirhanyenilmez.ampapi.auth.AuthProvider;
import com.bedirhanyenilmez.ampapi.auth.BasicAuthProvider;
import com.bedirhanyenilmez.ampapi.modules.CommonAPI;
import com.bedirhanyenilmez.ampapi.types.LoginResponse;
import com.bedirhanyenilmez.ampapi.types.StatusResponse;

public class Main {
    public static void main(String[] args) {
        try {
            // The third parameter is either used for 2FA logins, or if no password is specified
            // to use a remembered token from a previous login, or a service login token.
            AuthProvider authProvider =
                    BasicAuthProvider.builder()
                            .panelUrl("http://localhost:8080/")
                            .username("admin")
                            .password("myfancypassword123")
                            .token("")
                            .rememberMe(false)
                            .build();
            CommonAPI API = new CommonAPI(authProvider);

            // NOTE: THE AUTH FLOW BELOW CAN BE REPLACED WITH THE FOLLOWING:
            // authProvider.Login();
            // if (!authProvider.sessionId().isEmpty()) {
            //     ...
            // }

            LoginResponse loginResult =
                    API.Core.Login(
                            authProvider.username(),
                            authProvider.password(),
                            authProvider.token(),
                            authProvider.rememberMe())
                            .orOnErrorThrow(AMPAPIException::new);

            if (loginResult.success()) {
                System.out.println("Login successful");

                // Update the session ID
                authProvider.update(loginResult);

                // API call parameters are simply in the same order as shown in the
                // documentation.
                API.Core.SendConsoleMessage(
                        "say Hello Everyone, this message was sent from the Java API!");

                StatusResponse currentStatus = API.Core.GetStatus()
                        .orOnErrorThrow(AMPAPIException::new);
                double CPUUsagePercent = currentStatus.Metrics().get("CPU Usage").Percent();

                System.out.println("Current CPU usage is: " + CPUUsagePercent + "%");

            } else {
                System.out.println("Login failed");
                System.out.println(loginResult);
            }
        } catch (RuntimeException e) {
            // In reality, you'd handle this exception better
            throw new RuntimeException(e);
        }
    }
}
```

## Development

Install [mise](https://mise.jdx.dev/) and run `mise install`.

| Command | Purpose |
| --- | --- |
| `mise run build` | Build the library |
| `mise run lint` | Check formatting and licenses |
| `mise run format` | Apply Java formatting |
| `mise run spec:update "$AMP_URL" "$AMP_USERNAME" "$AMP_PASSWORD"` | Refresh specifications from AMP ADS |
| `mise run generate` | Regenerate Java from specifications |
| `mise run publish:local` | Publish to your local Maven repository |

## License

Licensed under the [MIT License](LICENSE). Based on [p0t4t0sandwich/ampapi](https://github.com/p0t4t0sandwich/ampapi). See [NOTICE](NOTICE) for attribution and upstream license locations.
