package main

import (
	"embed"
	"encoding/json"
	"flag"
	"io/fs"
	"log"
	"net/http"
)

//go:embed ui/*
var uiFS embed.FS

type infoResponse struct {
	App     string `json:"app"`
	Version string `json:"version"`
	Mode    string `json:"mode"`
}

func main() {
	addr := flag.String("addr", "127.0.0.1:7789", "listen address")
	flag.Parse()

	mux := http.NewServeMux()
	mux.HandleFunc("/api/hello", func(w http.ResponseWriter, r *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		json.NewEncoder(w).Encode(map[string]string{"hello": "nsvca-go"})
	})
	mux.HandleFunc("/api/info", func(w http.ResponseWriter, r *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		json.NewEncoder(w).Encode(infoResponse{
			App:     "nsvca-go",
			Version: "0.1.0",
			Mode:    "go-server-in-apk",
		})
	})

	// UI из embed (ui/* -> /)
	uiSub, err := fs.Sub(uiFS, "ui")
	if err != nil {
		log.Fatal(err)
	}
	mux.Handle("/", http.FileServer(http.FS(uiSub)))

	log.Printf("nsvca-go: listening on %s (UI embedded)", *addr)
	if err := http.ListenAndServe(*addr, mux); err != nil {
		log.Fatal(err)
	}
}
