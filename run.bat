javac -d bin (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp bin Main