JAVAC = javac
JAVA = java
SRC_DIR = src
BIN_DIR = bin
MAIN_CLASS = Main

.PHONY: all compile run rm

all: compile

compile:
	@mkdir -p $(BIN_DIR)
	$(JAVAC) -d $(BIN_DIR) $(SRC_DIR)/*.java

run: compile
	$(JAVA) -cp $(BIN_DIR) $(MAIN_CLASS)

rm:
	rm -rf $(BIN_DIR) $(SRC_DIR)/*.class