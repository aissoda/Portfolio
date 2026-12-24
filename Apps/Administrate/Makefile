.PHONY: up down run flint fdev fbuild

up:
	docker compose up -d

down:
	docker compose down

run:
	.\mvnw spring-boot:run

flint:
	npm --prefix $(FRONTEND) run lint

fdev:
	npm --prefix $(FRONTEND) run dev


fbuild:
	npm --prefix $(FRONTEND) run build
