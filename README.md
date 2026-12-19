# Foodguru
---
## Description
This is an app for finding recipes from the internet database with step‑by‑step instructions
for preparing them and for creating new, custom recipes (a local recipe book). The problem this app
solves is fundamental and often plagues many people, including myself — “what to cook?”.

## Functionality list
1. User can browse recipes
2. User can create/edit/delete recipe
3. App persist user’s created and saved recipes locally
4. App shows recipe of the day
5. App shows recipe details with photo, ingredients, description and cooking instructions
6. App shows user profile, from which he can access 2 basic lists of all user’s created and liked recipes
7. User can create new lists of his recipes (for example breakfasts, dinner, etc.)

## Current folder structure
![Folder structure](./folder-structure.png)

## Screen wireframes
<table>
  <tr>
    <td><img src="./design/wireframes/home_screen_wireframe.png" alt="Home wireframe"></td>
    <td><img src="./design/wireframes/search_screen_wireframe.png" alt="Search wireframe"></td>
    <td><img src="./design/wireframes/details_screen_wireframe.png" alt="Details wireframe"></td>
  </tr>
</table>

## Screen layouts
<table>
  <tr>
    <td><img src="./design/layouts/home_screen_layout.png" alt="Home Layout"></td>
    <td><img src="./design/layouts/search_screen_layout.png" alt="Search Layout"></td>
    <td><img src="./design/layouts/details_screen_layout.png" alt="Details Layout"></td>
  </tr>
</table>

## Screens light theme
<table>
  <tr>
    <td><img src="./design/screens/light/home.png" alt="Home Light"></td>
    <td><img src="./design/screens/light/search.png" alt="Search Light"></td>
    <td><img src="./design/screens/light/recipe_details.png" alt="Details Light"></td>
  </tr>
</table>

## Screens dark theme
<table>
  <tr>
    <td><img src="./design/screens/dark/home.png" alt="Home Dark"></td>
    <td><img src="./design/screens/dark/search.png" alt="Search Dark"></td>
    <td><img src="./design/screens/dark/recipe_details.png" alt="Details Dark"></td>
  </tr>
</table>

## App architecture
### Old
![App architecture](./design/architecture/app_architecture.jpg)

#### Trace one click
When the user on search screen taps the recipe card, the functions (events) are being invoked in this order:
`RecipeListCard:onClick` -> `SearchScreenContent:onRecipeClick` -> `SearchScreen:viewModel.onSearch(query)`

ViewModel's onSearch edits TextFieldState.text, triggering StateFlow emit updating uiState, showing new recipes list.

### Updated 
![App architecture](./design/architecture/app_architecture_updated.jpg)

#### Trace on click
When user on search screen taps the reload button, functions are being invoked up to `SearchViewModel`'s retry function, which calls `getRecipesAndTags` method, that directly manipulates with recipeRepository through coroutine API.

## Basic build run instruction
To build and run app, follow these steps:

1. Open Android Studio
2. Connect android device with debugging mode activated, or create a virtual device.
3. Click build app button

## Final exam version

### Demo video

[Download Demo Video](./design/docs/demo.mp4)

### Libraries
- AndroidX Core KTX
- Jetpack Compose UI
- Material 3
- Compose Material Icons Extended
- Compose BOM
- Activity Compose
- Lifecycle Runtime KTX
- Lifecycle ViewModel KTX
- Lifecycle ViewModel Compose
- Navigation Compose
- Navigation 3 Runtime
- Navigation 3 UI
- Room 3 Runtime
- Room 3 Compiler
- DataStore
- DataStore Preferences
- Coil Compose
- Coil Network OkHttp
- Retrofit
- Retrofit Gson Converter
- OkHttp
- OkHttp Logging Interceptor
- Kotlinx Serialization JSON
- Kotlin Coroutines Play Services
- Hilt Android
- Hilt Android Compiler
- Hilt Lifecycle ViewModel Compose
- Firebase Authentication
- Firebase Firestore
- Firebase Storage
- Firebase Cloud Messaging
- Firebase Analytics
- JUnit
- AndroidX JUnit
- Espresso
- Compose UI Test


### Architecture diagram
Same as in App architecture section

![project_tree.png](design/architecture/project_tree.png)


### Updated UI Screens

| Home                                   | Search                                   | Profile                                   | Create form                                     | Details                                          | Settings                                   |
|----------------------------------------|------------------------------------------|-------------------------------------------|-------------------------------------------------|--------------------------------------------------|--------------------------------------------|
| ![](./design/screens/updated/home.jpg) | ![](./design/screens/updated/search.jpg) | ![](./design/screens/updated/profile.jpg) | ![](./design/screens/updated/create_recipe.jpg) | ![](./design/screens/updated/recipe_details.jpg) | ![](./design/screens/updated/settings.jpg) |


### Functional Requirements 

| ID    | Functionality                                                  | Where Implemented                                                                            |
|-------|----------------------------------------------------------------|----------------------------------------------------------------------------------------------|
| FN-1  | APK installation and crash-free main flow                      | `MainActivity.kt`, `AndroidManifest.xml`                                                     |
| FN-2  | Full CRUD on main data                                         | `RecipeDao.kt`, `RecipeEntity.kt`, `RecipeRepositoryImpl.kt`, Create/Edit/Details ViewModels |
| FN-3  | Navigation Compose with at least 4 screens and route arguments | `FoodGuruNavHost.kt`, `Screen.kt`, `RecipeDetailsRoute.kt`                                   |
| FN-4  | REST API using Retrofit and JSON parsing                       | `RecipeApi.kt`, `NetworkRecipe.kt`, `RecipeMapper.kt`, `NetworkModule.kt`                    |
| FN-5  | Loading, Empty, Error and Retry states                         | Search and recipe screen UI states, ViewModels and Screens                                   |
| FN-6  | Room database with Entity, DAO and Flow                        | `RecipeEntity.kt`, `RecipeDao.kt`, `FoodGuruDatabase.kt`                                     |
| FN-7  | Persistent user settings using DataStore or SharedPreferences  | `SettingsDataStore.kt`, `SettingsRepository.kt`, `ProfileViewModel.kt`                       |
| FN-8  | API caching in Room and offline data access                    | `RecipeRepositoryImpl.kt`, `RecipeDao.kt`, `RecipeApi.kt`                                    |
| FN-9  | Lifecycle-aware state preservation and rememberSaveable        | Create/Search ViewModels, CreateRecipeScreen.kt                                              |
| FN-10 | Coroutines with viewModelScope and appropriate dispatchers     | Create/Search ViewModels, `RecipeRepositoryImpl.kt`                                          |
| FN-11 | Flow to StateFlow conversion and exception handling            | Search ViewModel, `RecipeRepositoryImpl.kt`                                                  |
| FN-12 | Device feature with runtime permission handling                | `ImagePicker.kt`, `AndroidManifest.xml`, permission-handling UI                              |
| FN-13 | Firebase Authentication with persistent sessions               | `FirebaseAuthDataSource.kt`, `AuthRepositoryImpl.kt`, `AuthViewModel.kt`                     |
| FN-14 | Firestore user data storage and owner-only security rules      | `FirestoreRecipeDataSource.kt`, `RecipeRepositoryImpl.kt`, `firestore.rules`                 |
| UI-1  | Jetpack Compose UI fundamentals                                | `presentation/` screens and components                                                       |
| UI-2  | LazyColumn/LazyRow with stable keys, Scaffold and TopAppBar    | Search and Saved Recipes screens                                                             |
| UI-3  | Custom Material 3 theme and typography                         | `Color.kt`, `Theme.kt`, `Type.kt`                                                            |
| UI-4  | Consistent design system, shared components, app name and icon | `presentation/shared/`, `presentation/theme/`, `strings.xml`, `mipmap/`                      |
| UI-5  | Functional dark theme                                          | `Theme.kt`, `Color.kt`, Compose screens                                                      |
| UI-6  | Portrait and landscape support                                 | Compose screens in `presentation/`                                                           |
| UI-7  | Accessibility and touch target compliance                      | Compose screens and shared components                                                        |
| UI-8  | Form validation, keyboard types, Snackbar and empty states     | CreateRecipeScreen.kt, CreateRecipeViewModel.kt, shared components                           |
| UI-9  | Meaningful Compose animations and screen transitions           | Compose screens, `FoodGuruNavHost.kt`                                                        |
| UI-10 | Correct Compose state management and state hoisting            | Compose screens, components and ViewModels                                                   |
| CQ-1  | Idiomatic Kotlin and structured UI state                       | `domain/model/`, `presentation/`, `data/`                                                    |
| CQ-2  | Null safety without unsafe assertions                          | `data/`, `domain/`, `presentation/`                                                          |
| CQ-3  | Clean architecture, naming and single responsibility           | `data/`, `domain/`, `presentation/`                                                          |
| CQ-4  | Lint compliance, no dead code and localized strings            | `app/src/main/`, `strings.xml`, `app/build.gradle.kts`                                       |