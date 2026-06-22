# Calculator Beginner Working Zip

This is a very simple Appium + Java project for your MIUI Calculator.

## What it does

It opens Calculator and performs:

```text
1 + 2 =
```

Then it prints:

```text
Expected Answer: 3
Test Passed: Calculator operation completed successfully
```

## Why this code uses ADB tap

Your phone gave Appium `.click()` gesture error earlier.  
Now ADB tap is working with status code 0, so this project uses the simple working way.

## How to run

1. Start Appium server:

```cmd
appium
```

2. Check your device:

```cmd
adb devices
```

Expected:

```text
5HWWDUDYA6U4JFKF    device
```

3. Import this project in Eclipse:

```text
File → Import → Maven → Existing Maven Projects
```

4. Run:

```text
src/test/java/tests/SimpleCalculatorTest.java
Right click → Run As → Java Application
```

## Note

This code is intentionally simple for beginner practice.
