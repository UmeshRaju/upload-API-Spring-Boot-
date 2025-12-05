# Spring Boot File Upload + Download API

This project demonstrates how to upload and download files using Spring Boot.

## ✨ Features
- Upload files (images, PDFs, docs, etc.) via REST API

- Store files safely in a local uploads/ directory (auto‑created on startup)

- Download files by filename with proper HTTP headers

- Unique filenames using UUIDs to prevent overwriting

- Validation & error handling for empty or missing files

- Configurable upload size limits via application.properties

## 🚀 Why this project
This project is a hands‑on practice exercise to strengthen backend skills in:

- REST API design with Spring Boot

- File I/O and resource management in Java

- Separation of concerns (Controller vs Service layers)

- Exception handling and validation best practices

It’s a great addition to a portfolio because file handling is a real‑world requirement in many applications (social media, e‑commerce, enterprise apps).

## 📂 How it works
- Upload: Send a POST /files/upload request with a file.

- The file is saved in the uploads/ folder with a unique name.

- Download: Send a GET /files/download/{filename} request.

The file is streamed back to the client with proper headers so the browser saves it in the Downloads folder.


## Run
```bash
mvn spring-boot:run
```
## Usage
## Upload:

```
curl -F "file=@test.pdf" http://localhost:8080/files/upload
```

## Download:

```aiignore
curl -O http://localhost:8080/files/download/{filename}
```

## Tech Stack

- spring boot
- REST API
- Local file storage

## GitIgnore

- /target
- /uploads
- .*log

