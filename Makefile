.PHONY: fmt
fmt: fmt-c fmt-clj fmt-rs

.PHONY: fmt-c
fmt-c:
	@./scripts/fmt-c

.PHONY: fmt-clj
fmt-clj:
	@./scripts/fmt-clj

.PHONY: fmt-rs
fmt-rs:
	@./scripts/fmt-rs

