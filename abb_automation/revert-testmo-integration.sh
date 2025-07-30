#!/bin/bash

echo "Reverting TestMo integration changes..."

# Restore CucumberExtentListener.java from backup
if [ -f "src/test/java/com/automation/listeners/CucumberExtentListener.java.backup" ]; then
    cp src/test/java/com/automation/listeners/CucumberExtentListener.java.backup src/test/java/com/automation/listeners/CucumberExtentListener.java
    echo "✅ Restored CucumberExtentListener.java from backup"
else
    echo "❌ Backup file not found: CucumberExtentListener.java.backup"
fi

# Restore TestListener.java from backup
if [ -f "src/test/java/com/automation/listeners/TestListener.java.backup" ]; then
    cp src/test/java/com/automation/listeners/TestListener.java.backup src/test/java/com/automation/listeners/TestListener.java
    echo "✅ Restored TestListener.java from backup"
else
    echo "❌ Backup file not found: TestListener.java.backup"
fi

echo "Revert completed!"
echo "You can now run your tests without TestMo integration." 