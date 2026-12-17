# 용사 이후 자동 배포

- 공식 사이트: https://dfsdsfadsf.github.io/after-the-hero/
- 영구 패키지: com.afterthehero.stable. 최초 v43은 v42 게임 콘텐츠 그대로의 새 서명 배포판이며 이전 앱과 별도 설치된다. 기존 로컬 저장 데이터는 자동 이전되지 않는다.
- 원본 게임 HTML: game/game.html.part-00 및 game/game.html.part-01을 순서대로 바이트 결합. game/release-config.json에 길이와 SHA-256 및 버전 기록.
- 최초에는 두 파일을 game/ 폴더에 같은 커밋으로 업로드한다. 이후 game/ 또는 android/ 변경 시 자동 빌드한다. Actions의 Build and publish After The Hero에서 수동 실행도 가능하다.
- Secrets: ANDROID_KEYSTORE_BASE64, ANDROID_KEYSTORE_PASSWORD, ANDROID_KEY_ALIAS, ANDROID_KEY_PASSWORD. 개인 키와 암호는 저장소에 커밋하거나 공개하지 않는다.
- 빌드는 Android SDK, javac, d8, aapt2, zipalign, apksigner를 사용한다. 기존 공개 영구 배포판의 인증서 SHA-256과 새 인증서가 다르면 중단한다. 파일 검증이 통과한 후에만 draft 릴리스를 공개한다.
- 새 버전은 release-config.json의 version을 증가시키고 date, title, items, history, source.parts/bytes/sha256을 수정한다. 동일 태그를 덮어쓰지 않는다. 실패한 미공개 draft가 남으면 원인을 확인한 뒤 그 draft만 삭제하고 재실행한다.
- 사이트는 GitHub Releases latest API에서 검증된 릴리스 메타데이터와 첨부 파일을 읽는다. API 장애 시 릴리스 목록을 통해 직접 받을 수 있다. Pages는 Settings > Pages > Deploy from a branch > main > /(root) > Save를 사용한다.
- 릴리스에 포함된 release.json은 정확한 빌드 결과 및 인증서 지문을 기록한다. 저장소 루트의 release.json은 기존 v41 fallback이다. 계정 서버와 인앱 업데이트 서버는 변경하지 않는다.
