# Testing Strategy

## Evaluation Scope

Testing will be tracked in `Offline_Assistant_Test_Tracker.xlsx` (at the project root, when added) and will cover:

1. **Latency & Timing**
   - STT model loading time
   - STT inference time
   - SLM (`Qwen2.5-0.5B-Instruct`) model loading time
   - SLM inference time
   - End-to-end task completion time

2. **Memory & Thermal**
   - Application RAM usage and peak memory
   - Battery temperature and Android thermal status

3. **Battery**
   - Battery level before and after complete task execution
   - *Note:* Battery consumption is monitored across the complete task workflow; we do not claim precise energy consumption for individual commands.

4. **Functional Accuracy & Offline Behavior**
   - Intent recognition correctness (alarms, notes, reminders, calendar events)
   - Parameter extraction correctness
   - Whether the requested task was successfully scheduled
   - Offline functionality (Wi-Fi and mobile data disabled)
   - Errors and failure observations

## Current Test Baseline

- Microphone capture and `.m4a` recording verified offline on a physical Android device.
- STT, SLM, and scheduling tests are pending implementation.
