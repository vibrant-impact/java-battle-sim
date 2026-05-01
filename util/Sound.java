

package util;
import javax.sound.midi.*;

public class Sound {
    public void playResultSound(boolean isWin) {
        try {
            Synthesizer synth = MidiSystem.getSynthesizer();
            synth.open();
            MidiChannel[] channels = synth.getChannels();
            int instrument = 56; 
            channels[0].programChange(instrument);
            // Victory Sequence (Notes: C5, E5, G5, C6)
            int[] notes = {60, 64, 67, 72};
        
        if (isWin) {
            for (int note : notes) {
                channels[0].noteOn(note, 90); // Note, Velocity (Volume)
                Thread.sleep(150); // Timing
            }

            // Sustained final note
            Thread.sleep(500);
            for (int note : notes) {
                channels[0].noteOff(note);
            }
        } else {
            // 3. Play descending, dissonant notes (MIDI note numbers)
            // A "defeat" tone: D5, C#5, C5, B4, A#4...
            int[] defeatNotes = {74, 73, 72, 71, 70, 69, 68, 67, 60, 50};
            int velocity = 90; // Volume

            for (int note : defeatNotes) {
                channels[0].noteOn(note, velocity);
                Thread.sleep(150); // Fast tempo
                channels[0].noteOff(note);
            }

        }
        Thread.sleep(500);
        synth.close();
        } catch (Exception e) {
            System.out.println("Sound error: " + e.getMessage());
        }
    }

    public static void winnerSound() {
        try {
            // 1. Initialize and open the Sequencer
            Sequencer sequencer = MidiSystem.getSequencer();
            sequencer.open();

            // 2. Create the sequence and track
            Sequence sequence = new Sequence(Sequence.PPQ, 4);
            Track track = sequence.createTrack();

            // 3. Set Instrument to Flute (73) via a ShortMessage on the track
            // This ensures the Sequencer knows which instrument to use
            ShortMessage instrumentChange = new ShortMessage();
            instrumentChange.setMessage(ShortMessage.PROGRAM_CHANGE, 0, 73, 0);
            track.add(new MidiEvent(instrumentChange, 0));

            // 4. Define upbeat melody
            int[] notes = {72, 79, 76, 84, 79, 76, 79, 72};
            int velocity = 100;
            long tick = 0;

            for (int note : notes) {
                // Note On
                track.add(createNoteEvent(ShortMessage.NOTE_ON, note, velocity, tick));
                // Note Off (2 ticks later for that "staccato" airy feel)
                track.add(createNoteEvent(ShortMessage.NOTE_OFF, note, velocity, tick + 2));
                tick += 3; // Space between notes
            }

            // 5. Play it!
            sequencer.setSequence(sequence);
            sequencer.setTempoInBPM(160);
            sequencer.start();

            // Keep thread alive for 4 seconds so we can hear the Flute!
            Thread.sleep(4000);
            sequencer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    


    public static void loserSound() {
        try {
            Synthesizer synth = MidiSystem.getSynthesizer();
            synth.open();
            MidiChannel[] channels = synth.getChannels();
            
            // Channel 0, Instrument 49 (Slow Strings/String Ensemble 1)
            channels[0].programChange(49);
            
            // Slow velocity for emotional, soft sound
            int velocity = 65; 

            // C Minor Chord (Sad)
            int[] notes = {48, 51, 55}; // C3, Eb3, G3
            
            for (int note : notes) {
                channels[0].noteOn(note, velocity);
            }
            
            Thread.sleep(3000); // Hold for 3 seconds
            
            for (int note : notes) {
                channels[0].noteOff(note);
            }
            
            synth.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Helper method to create MIDI events
    private static MidiEvent createNoteEvent(int command, int note, int velocity, long tick) throws InvalidMidiDataException {
        ShortMessage message = new ShortMessage();
        // 0 is the channel (Channel 1)
        message.setMessage(command, 0, note, velocity);
        return new MidiEvent(message, tick);
    }
}


