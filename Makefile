.PHONY: build go-build apk test check clean

GO_DIR := go
BUILD_DIR := build
APK := $(BUILD_DIR)/nsvca-go.apk
SERVER_BIN := $(BUILD_DIR)/libnsvca-server.so

build: go-build apk

go-build:
	mkdir -p $(BUILD_DIR)
	mkdir -p $(BUILD_DIR)/jniLibs/arm64-v8a
	cd $(GO_DIR) && CGO_ENABLED=0 GOOS=android GOARCH=arm64 go build -o ../$(BUILD_DIR)/jniLibs/arm64-v8a/libnsvca-server.so ./cmd/server
	@echo go build: $(SERVER_BIN)

apk: go-build
	wta build -c wta.yaml -out $(APK)
	@echo APK: $(APK)

test:
	cd $(GO_DIR) && go test ./...
	cd $(GO_DIR) && go vet ./...

check: build test
	@echo all green

clean:
	rm -rf $(BUILD_DIR)
