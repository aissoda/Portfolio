.PHONY: up down test lint check run fix

up:
	docker compose up -d

down:
	docker compose down

run:
	.\mvnw spring-boot:run

test:
	.\mvnw test
	cd frontend && npm test

lint:
	.\mvnw spotless:check
	cd frontend && npm run lint

fix:
	.\mvnw -q spotless:apply
	cd frontend && npm run lint:fix

check: lint test