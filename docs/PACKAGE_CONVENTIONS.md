# Package Conventions

- Base package: `com.walkingassistance.app`
- Module package rules:
  - `app`: `com.walkingassistance.app`
  - `core:common`: `com.walkingassistance.core.common`
  - `core:designsystem`: `com.walkingassistance.core.designsystem`
  - `core:network`: `com.walkingassistance.core.network`
  - `core:database`: `com.walkingassistance.core.database`
  - `feature:auth`: `com.walkingassistance.feature.auth`
  - `feature:walker`: `com.walkingassistance.feature.walker`
  - `feature:guardian`: `com.walkingassistance.feature.guardian`

- Layer package rules inside feature modules:
  - `presentation` (Composable, ViewModel, Contract)
  - `domain` (UseCase, Entity)
  - `data` (Repository impl, data source)

- Naming:
  - Screen: `XxxScreen`
  - ViewModel: `XxxViewModel`
  - State/Event/Effect: `XxxContract`
  - Route: `XxxRoute`
