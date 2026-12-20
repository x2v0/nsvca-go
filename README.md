# nsvca-go

Переписывание NSVCa по нашему кредо: **Go-сервер в APK + vanilla HTML/JS/CSS**.

## Кредо

- **Backend:** Go-сервер (`libnsvca-server.so`, `GOOS=android GOARCH=arm64 CGO_ENABLED=0`) — HTTP на `127.0.0.1:7789`.
- **Frontend:** vanilla HTML/JS/CSS (`ui/`), встроен в бинарник через `//go:embed ui/*`.
- **Мост:** `JavaBridge` (Process + JSON-RPC).
- **Сборка:** `wta build -c wta.yaml` (~20 сек, без Gradle).
- **Проверка:** `go test ./...`, `go vet ./...`, `make check`.

## Сравнение с NSVCa (оригинал)

| | NSVCa (Java) | nsvca-go (наше кредо) |
|---|---|---|
| Backend | Java WebView-обёртка | Go-сервер в APK |
| Frontend | внешний сайт (`ns.fiber-gate.ru`) | vanilla HTML/JS/CSS (встроен) |
| Мост | `@JavascriptInterface` | `Process` + JSON-RPC |
| Сборка | Gradle (Android Studio) | `wta build` (~20 сек) |
| Проверка | — | `go test`, `go vet`, `make check` |

## Структура

```
go/cmd/server/main.go    # HTTP + UI (embed)
go/cmd/server/ui/        # index.html, app.js, style.css
android/MainActivity.java
android/JavaBridge.java
wta.yaml
Makefile
```

## Скриншоты

![nsvca-go — /api/hello](docs/nsvca-go-1.jpg)
![nsvca-go — /api/info](docs/nsvca-go-2.jpg)

## Сборка

```bash
make build   # go build + wta build -> build/nsvca-go.apk
make test    # go test + go vet
make check   # build + test
```

## Лицензия

MIT
