#!/bin/bash
# Environment setup for ordering-system project

# Set project root
export PROJECT_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"

# Add .env/bin to PATH
export PATH="$PROJECT_ROOT/.env/bin:$PATH"

# Java classpath setup
export CLASSPATH="$PROJECT_ROOT/target/classes:$PROJECT_ROOT/libs/*"

# Aliases or functions for common tasks
mk() {
    case "$1" in
        build)
            echo "Building project..."
            mk_build
            ;;
        run-tests)
            echo "Running tests..."
            mk_run_tests
            ;;
        run)
            shift
            mk_run "$@"
            ;;
        clean)
            echo "Cleaning project..."
            mk_clean
            ;;
        *)
            echo "Usage: mk {build|run-tests|run|clean}"
            ;;
    esac
}

mk_build() {
    # Create directories
    mkdir -p target/classes target/test-classes
    
    # Find and compile Java files
    find src/main/java -name "*.java" > sources.txt
    javac -cp "libs/*" -d target/classes @sources.txt
    rm sources.txt
    
    # Compile tests if they exist
    if [ -d "src/tests" ]; then
        find src/tests -name "*.java" > test-sources.txt
        javac -cp "target/classes:libs/*" -d target/test-classes @test-sources.txt
        rm test-sources.txt
    fi
    
    # Create jar
    jar cf target/application-1.0.0-SNAPSHOT.jar -C target/classes .
    
    echo "Build completed!"
}

mk_run_tests() {
    if [ ! -f "libs/junit-platform-console-standalone-1.9.2.jar" ]; then
        echo "JUnit JAR not found in libs/"
        return 1
    fi
    
    java -jar libs/junit-platform-console-standalone-1.9.2.jar \
        --class-path "target/classes:target/test-classes:libs/*" \
        --scan-class-path \
        --details=tree
}

mk_run() {
    if [ $# -eq 0 ]; then
        java -cp "target/classes:libs/*" se1.Main
    else
        java -cp "target/classes:libs/*" se1.Main "$@"
    fi
}

mk_clean() {
    rm -rf target
    rm -f sources.txt test-sources.txt
    echo "Clean completed!"
}

echo "Environment setup complete for ordering-system"
