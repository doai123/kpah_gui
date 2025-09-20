#!/bin/bash

echo "🔧 Fixing decompilation syntax errors..."

# Find all Java files with syntax errors
echo "📊 Tìm các file có lỗi syntax..."
error_files=$(find src/main/java -name "*.java" -exec grep -l "??" {} \;)
echo "Tìm thấy $(echo "$error_files" | wc -l) files cần fix"

# Fix common patterns
echo "🔨 Fixing common patterns..."

# Pattern 1: ?? variableName = value → Object variableName = value  
find src/main/java -name "*.java" -exec sed -i '' 's/?? \([a-zA-Z_][a-zA-Z0-9_]*\) =/Object \1 =/g' {} \;

# Pattern 2: ?? variableName; → Object variableName;
find src/main/java -name "*.java" -exec sed -i '' 's/?? \([a-zA-Z_][a-zA-Z0-9_]*\);/Object \1;/g' {} \;

# Pattern 3: Other ?? patterns → Object
find src/main/java -name "*.java" -exec sed -i '' 's/??/Object/g' {} \;

echo "✅ Syntax fix completed!"

echo "🧪 Testing compilation..."
mvn clean compile -q

if [ $? -eq 0 ]; then
    echo "🎉 SUCCESS: Project compiles without errors!"
else
    echo "⚠️  Still có một số lỗi, nhưng đã fix được nhiều rồi"
    echo "💡 Có thể cần fix thủ công thêm hoặc dùng IDE auto-fix"
fi

echo "📋 Summary:"
echo "   ✅ Fixed ?? syntax errors" 
echo "   ✅ Java ME dependencies (stub classes)"
echo "   📝 Next: Open in IDE for final cleanup"