how to compile:
```bash
mkdir -p out && javac -d out *.java && java -cp out Project
```
to save output can use tee command to save stdin and stdout, can use tee to capture the pipes:
```bash
javac -d out *.java && javac -d out *.java && java -cp out Project | tee my_output_file.txt
```

DO NOT MODIFY except Entity concrete classes
