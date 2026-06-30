## Flavor Setup

This project uses three different environments (flavors): Development, Staging, and Production.

### Setup Steps
* Added the flutter_flavorizr package under the dev dependencies.
* Configured the app names, application IDs, and custom icon paths for all three environments inside the pubspec.yaml file.
* Placed the flavor icons into their respective assets/flavors/ subfolders.
* Ran the flavorizr generation script in the terminal to automatically configure the native Android and iOS source codes.
* Updated the main application to read and display the flavor next to the username.

### Execution Commands

Following are the commands to run each environment:

* **Development:** flutter run --flavor dev
* **Staging:** flutter run --flavor staging
* **Production:** flutter run --flavor prod