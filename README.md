# Shoreline Addon Template

A template to make addons for Shoreline 1.0 beta-25

## Getting Started

### Use GitHub Template (Recommended)

- Click the green Use this template button on the top right of this repository.
- This creates a new repository based on the template with a clean commit history.

### Clone Manually

- You can also clone the repository manually:
```shell
git clone --depth 1 https://github.com/strictpvp/shoreline-addon-template yourAddonName
cd your-addon-name
rm -rf .git
git init
git add .
git commit -m "Initial commit"
```

## Development

- This template targets **Minecraft 1.21.1**.
- The addon is built using **Fabric** and requires **Fabric API** to be present.
- Shoreline is provided as a local dependency:
    - The Shoreline client JAR is located in the `libs/` directory.
- **[Baritone](https://github.com/cabaletta/baritone/) is required** and must be included as a dependency alongside Shoreline.

### Building

- To build the addon, run the Gradle `build` task:
  ```bash
  ./gradlew build
  ```
- The compiled addon JAR will be generated in:
  ```
  ./build/libs/
  ```