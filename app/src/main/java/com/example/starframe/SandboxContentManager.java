package com.example.starframe;

public class SandboxContentManager {
    
    public static class SandboxContent {
        public String titleEn;
        public String titleTa;
        public String vibeEn;
        public String vibeTa;
        public String descEnPreset;
        public String descEnCustom;
        public String descTaPreset;
        public String descTaCustom;

        public SandboxContent(String titleEn, String titleTa, String vibeEn, String vibeTa,
                              String descEnPreset, String descEnCustom,
                              String descTaPreset, String descTaCustom) {
            this.titleEn = titleEn;
            this.titleTa = titleTa;
            this.vibeEn = vibeEn;
            this.vibeTa = vibeTa;
            this.descEnPreset = descEnPreset;
            this.descEnCustom = descEnCustom;
            this.descTaPreset = descTaPreset;
            this.descTaCustom = descTaCustom;
        }
    }

    public static SandboxContent getContent(int panIndex, int heightIndex, int focusIndex) {
        // panIndex: 0 = Left, 1 = Center, 2 = Right
        // heightIndex: 0 = Low, 1 = Eye, 2 = High
        // focusIndex: 0 = Foreground, 1 = Background

        String titleEn = "";
        String titleTa = "";
        String vibeEn = "";
        String vibeTa = "";
        String descEnPreset = "";
        String descEnCustom = "";
        String descTaPreset = "";
        String descTaCustom = "";

        // Determine Titles
        String pEn = (panIndex == 0) ? "Left-Aligned" : ((panIndex == 2) ? "Right-Aligned" : "Centered");
        String pTa = (panIndex == 0) ? "இடது சீரமைப்பு" : ((panIndex == 2) ? "வலது சீரமைப்பு" : "மையச் சீரமைப்பு");
        String hEn = (heightIndex == 0) ? "Low Angle" : ((heightIndex == 2) ? "High Angle" : "Eye-Level");
        String hTa = (heightIndex == 0) ? "லோ ஆங்கிள்" : ((heightIndex == 2) ? "ஹை ஆங்கிள்" : "ஐ-லெவல்");
        String fEn = (focusIndex == 0) ? "Foreground Focus" : "Background Focus";
        String fTa = (focusIndex == 0) ? "முன்பக்க ஃபோகஸ்" : "பின்னணி ஃபோகஸ்";

        titleEn = hEn + " + " + pEn + " (" + fEn + ")";
        titleTa = hTa + " + " + pTa + " (" + fTa + ")";

        // Fill combinations
        if (panIndex == 0 && heightIndex == 0 && focusIndex == 0) {
            vibeEn = "UNSEEN DOMINANCE / INTRIGUE";
            vibeTa = "மறைமுக ஆதிக்கம் / மர்மம்";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Shifted left, character is placed on the left third of the screen.\n" +
                    "• Camera Height: Low angle looking upwards.\n" +
                    "• Focus Pull: Focused on the foreground clipboard, blurring the character behind.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "By placing the camera low and looking up, we create a sense of scale and power. However, because the focus is kept sharp on the foreground clipboard, it signals to the audience that the contents of this document hold critical dramatic importance. The character behind is blurred and positioned on the left third, suggesting they are unaware of or currently dominated by whatever secret or contract is written in the foreground.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Panned to the left boundary.\n" +
                    "• Camera Height: Low angle looking up at the scene.\n" +
                    "• Focus Pull: Sharp focus on the foreground prop, blurring your custom background photo.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "This creates a low-angle composition focusing on a foreground element. Your custom scene in the background is blurred and shifted, suggesting that the foreground object is the key driver of the scene's power dynamic, while your background subject remains secondary or oblivious to its impact.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: இடது பக்கமாக நகர்த்தப்பட்டு, கதாபாத்திரம் இடதுபுறத்தில் உள்ளது.\n" +
                    "• கேமரா உயரம்: கீழ் கோணத்தில் (Low Angle) இருந்து மேல் நோக்கி பார்க்கிறது.\n" +
                    "• ஃபோகஸ்: முன்பக்கத்தில் உள்ள நோட்புக் தெளிவாகவும், பின்னால் உள்ள நபர் மங்கலாகவும் உள்ளனர்.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "கேமரா கீழ் கோணத்தில் இருப்பதால் காட்சிக்கு ஒரு கம்பீரம் கிடைக்கிறது. ஆனால், ஃபோகஸ் முன்பக்கம் உள்ள கோப்பில் இருப்பதால், அதில் ஏதோ முக்கியமான ரகசியம் அல்லது ஒப்பந்தம் இருப்பதை நேயர்களுக்கு உணர்த்துகிறது. பின்னால் உள்ள நபர் மங்கலாக இருப்பதால், அவருக்கும் தெரியாமல் அந்த ஆவணம் அவரை ஆதிக்கம் செலுத்துகிறது என்பதை காட்டுகிறது.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: கேமரா இடதுபுறம் திருப்பப்பட்டுள்ளது.\n" +
                    "• கேமரா உயரம்: கீழ் கோணத்தில் (Low Angle) இருந்து காட்சியை பார்க்கிறது.\n" +
                    "• ஃபோகஸ்: முன்பக்க பொருள் தெளிவாகவும், நீங்கள் அப்லோட் செய்த பின்னணிப் படம் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இந்த அமைப்பு முன்பக்கப் பொருளுக்கு அதிக முக்கியத்துவம் தருகிறது. நீங்கள் அப்லோட் செய்த பின்னணி காட்சியில் உள்ள நபர் அல்லது பொருள் மங்கலாகி இடதுபுறம் நகர்வதால், முன்பக்கப் பொருள் தான் அந்த காட்சியின் ரகசியத்தையோ அல்லது கதையின் அடுத்த திருப்பத்தையோ தீர்மானிக்கிறது என்பதை உணர்த்துகிறது.";
        }
        else if (panIndex == 0 && heightIndex == 0 && focusIndex == 1) {
            vibeEn = "COLD POWER & THREAT";
            vibeTa = "கொடுங்கோன்மை / அச்சுறுத்தல்";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Left-aligned composition.\n" +
                    "• Camera Height: Low angle looking upward.\n" +
                    "• Focus Pull: Focused on the character in the background, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "Looking up at the character gives them absolute physical dominance. However, because they are pushed to the left third of the screen looking left, they have very little 'looking room' (eyeline room). This creates immediate visual friction, making the character feel trapped, menacing, and emotionally unstable. It is a classic shot setup for an imposing villain or a powerful figure facing a psychological wall.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Left-aligned.\n" +
                    "• Camera Height: Low angle looking upward.\n" +
                    "• Focus Pull: Focused on your custom background photo, blurring the foreground prop.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "This shot grants power to your uploaded subject via the low angle. Pushing them to the left third cuts off their breathing room. The sharp focus on your subject combined with the cramped space creates a tense, powerful, and confrontational visual state.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: கதாபாத்திரம் திரையின் இடதுபுறத்தில் வைக்கப்பட்டுள்ளது.\n" +
                    "• கேமரா உயரம்: கீழ் கோணத்தில் இருந்து மேல் நோக்கி பார்க்கிறது.\n" +
                    "• ஃபோகஸ்: பின்னால் உள்ள கதாபாத்திரம் தெளிவாகவும், முன்பக்க பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "கீழ் கோணம் கதாபாத்திரத்திற்கு ஒரு அச்சுறுத்தும் சக்தியைத் தருகிறது. ஆனால், அவர் இடதுபுறம் நெருக்கமாக இருப்பதால் அவருக்கு முன்னால் 'பார்க்கும் இடம்' (Looking Room) மிகக் குறைவாக உள்ளது. இது ஒருவித பதற்றத்தையும் அச்சுறுத்தலையும் உருவாக்குகிறது. ஒரு வில்லன் கதாபாத்திரத்தையோ அல்லது மனதிற்குள் வஞ்சகம் வைத்துள்ள ஒரு சக்திவாய்ந்த மனிதரையோ காட்ட இந்த அமைப்பு உதவும்.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: இடதுபுற சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: லோ ஆங்கிள் (கீழ் கோணம்).\n" +
                    "• ஃபோகஸ்: நீங்கள் அப்லோட் செய்த பின்னணி படம் தெளிவாகவும், முன்பக்க பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இந்த லோ ஆங்கிள் உங்கள் பின்னணிப் படத்திற்கு ஒரு கம்பீரமான வலிமையைத் தருகிறது. அதே நேரம், படம் இடதுபுறமாக நகர்ந்திருப்பதால், காட்சியின் இடவெளி குறுகி ஒருவித அழுத்தத்தை ஏற்படுத்துகிறது. இது உங்கள் கதையின் முக்கிய கதாபாத்திரம் அச்சுறுத்தலாக அல்லது பெரும் குழப்பத்தில் இருப்பதை சித்தரிக்கிறது.";
        }
        else if (panIndex == 0 && heightIndex == 1 && focusIndex == 0) {
            vibeEn = "INVESTIGATIVE SUSPENSE";
            vibeTa = "துப்பறியும் மர்மம் / விசாரணை";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Left-aligned.\n" +
                    "• Camera Height: Eye-level (neutral view).\n" +
                    "• Focus Pull: Focused on the foreground clipboard, blurring the character behind.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "The eye-level camera establishes a neutral, objective perspective. By shifting focus to the foreground clipboard, the audience feels like an active investigator reading a document. The character is placed on the left, out-of-focus, suggesting they are either unaware of the investigation or that their fate is quietly being decided by this paper.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Left-aligned.\n" +
                    "• Camera Height: Neutral eye-level view.\n" +
                    "• Focus Pull: Focused on the foreground prop, blurring your custom scene.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "An eye-level neutral perspective focusing on the foreground. This composition guides the viewer to examine the foreground item as a key clue or obstacle, while your custom uploaded scene remains a quiet, blurred backdrop context.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: இடதுபுறம் சீரமைக்கப்பட்டுள்ளது.\n" +
                    "• கேமரா உயரம்: நேராக கண் மட்டத்தில் (Eye-Level) உள்ளது.\n" +
                    "• ஃபோகஸ்: முன்பக்க கோப்பு தெளிவாகவும், பின்னால் உள்ள நபர் மங்கலாகவும் உள்ளனர்.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "கண் மட்ட கேமரா நேயர்களை ஒரு சாட்சியாக மாற்றுகிறது. முன்பக்க கோப்பில் கவனம் இருப்பதால், நேயர்கள் ஒரு துப்பறியும் அதிகாரியைப் போல கோப்பை உற்றுநோக்குகிறார்கள். பின்னால் இருக்கும் நபர் மங்கலாக இருப்பதால், அவர் விசாரணைக்கு உட்படுத்தப்படுகிறார் அல்லது அந்த கோப்பில் உள்ள உண்மைக்கு கட்டுப்பட்டவராக இருக்கிறார் என்று பொருள்.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: இடதுபுறம் திருப்பப்பட்டுள்ளது.\n" +
                    "• கேமரா உயரம்: கண் மட்டம் (சமநிலை கோணம்).\n" +
                    "• ஃபோகஸ்: முன்பக்க பொருள் தெளிவாகவும், பின்னணிப் படம் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இது ஒரு சாதாரண கண் மட்டக் காட்சியாகும். இதில் முன்பக்கப் பொருள் தெளிவாகக் காட்டப்படுவதால், நேயர்கள் முதலில் அதை கவனிப்பார்கள். உங்கள் அப்லோட் செய்த படம் மங்கலாக இருப்பதால், அந்த பொருள் எதைக் குறிக்கிறது அல்லது காட்சியின் அடுத்த கட்ட விசாரணை என்ன என்பதை இது உணர்த்துகிறது.";
        }
        else if (panIndex == 0 && heightIndex == 1 && focusIndex == 1) {
            vibeEn = "INTERNAL CONFLICT / TRAPPED";
            vibeTa = "மனப் போராட்டம் / மாட்டிக்கொண்ட உணர்வு";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Left-aligned.\n" +
                    "• Camera Height: Eye-level (neutral view).\n" +
                    "• Focus Pull: Focused on the character's face, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "At eye-level, the audience connects directly with the character's emotion. Pushing them to the left third of the screen with no looking room in front of them suggests a deep emotional barrier. The character looks trapped by their circumstances, holding back secrets or struggling with a heavy internal decision. The blurred clipboard in the foreground represents the trigger of their conflict.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Left-aligned.\n" +
                    "• Camera Height: Eye-level.\n" +
                    "• Focus Pull: Focused on your custom background photo, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "This eye-level focus on your uploaded scene creates empathy. However, because the composition limits their looking space (left third), it implies that your subject is experiencing stagnation, anxiety, or internal conflict, with the blurred foreground serving as an emotional anchor.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: இடதுபுறம் கதாபாத்திரம் நெருக்கமாக உள்ளது.\n" +
                    "• கேமரா உயரம்: கண் மட்டத்தில் நேராக உள்ளது.\n" +
                    "• ஃபோகஸ்: பின்னால் உள்ள கதாபாத்திரம் தெளிவாகவும், முன்பக்கப் பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "கண் மட்டம் என்பதால் கதாபாத்திரத்தின் உணர்ச்சிகளை நேயர்கள் நேரடியாக புரிந்து கொள்ள முடியும். ஆனால், இடதுபுறம் அவர் ஒடுங்கியிருப்பதாலும், பார்க்க இடமில்லாததாலும் அவர் ஏதோ ஒரு சூழ்நிலையில் சிக்கிக் கொண்டு தவிப்பதை இது காட்டுகிறது. முன்பக்க மங்கலான பொருள் அவரின் தற்போதைய மன போராட்டத்திற்கு காரணமாக இருக்கலாம்.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: இடதுபுற சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: கண் மட்டம்.\n" +
                    "• ஃபோகஸ்: நீங்கள் அப்லோட் செய்த பின்னணி படம் தெளிவாகவும், முன்பக்க பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இந்த கண் மட்ட ஃபோகஸ் உங்கள் படத்தோடு நேயர்களுக்கு ஒரு நேரடித் தொடர்பை ஏற்படுத்துகிறது. ஆனால், இடப்பக்கமாக காட்சியின் கவனம் குவிக்கப்பட்டுள்ளதால், அது கதாபாத்திரத்தின் ரகசியமான சிந்தனையையோ அல்லது அவர்களின் இக்கட்டான சூழ்நிலையையோ பிரதிபலிக்கிறது.";
        }
        else if (panIndex == 0 && heightIndex == 2 && focusIndex == 0) {
            vibeEn = "OVERWHELMING OPPRESSION";
            vibeTa = "பெரும் அழுத்தம் / விதியின் பிடி";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Left-aligned.\n" +
                    "• Camera Height: High angle looking down.\n" +
                    "• Focus Pull: Focused on the foreground clipboard, blurring the character.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "The high angle looking down immediately diminishes the character, making them look small and weak. By keeping the focus on the foreground clipboard while the character is blurred and pushed to the left, we create a sense of predetermined defeat. The character is powerless against the rules, contract, or information written in front of them.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Left-aligned.\n" +
                    "• Camera Height: High angle looking down.\n" +
                    "• Focus Pull: Focused on the foreground prop, blurring your custom background photo.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "Looking down from a high angle diminishes your background subject. By focusing on the foreground prop and leaving your custom scene blurred in a tight left corner, it visually expresses that your subject is helpless under the pressure of the foreground element.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: இடதுபுற சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: உயர் கோணம் (High Angle) - மேலிருந்து கீழ் நோக்கி பார்க்கிறது.\n" +
                    "• ஃபோகஸ்: முன்பக்கக் கோப்பு தெளிவாகவும், பின்னால் உள்ள நபர் மங்கலாகவும் உள்ளார்.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "உயர் கோணம் கதாபாத்திரத்தின் பலவீனத்தை வெளிப்படுத்துகிறது. மேலும், ஃபோகஸ் முன்பக்கம் உள்ள கோப்பில் இருப்பதால், அந்த நபர் அந்தக் கோப்பில் உள்ள விதிகளுக்கோ அல்லது அதிகாரத்திற்கோ அடிபணிந்து கிடக்கிறார் என்பதை இது காட்டுகிறது. அவர் தனது சூழ்நிலைக்கு எதிராக எதுவும் செய்ய முடியாத பலவீனமான நிலையில் உள்ளார்.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: இடதுபுற சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: மேலிருந்து கீழ் நோக்கிய உயர் கோணம்.\n" +
                    "• ஃபோகஸ்: முன்பக்க பொருள் தெளிவாகவும், பின்னணிப் படம் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "உயர் கோணம் உங்கள் பின்னணிப் படத்திற்கு ஒரு பலவீனமான தன்மையைத் தருகிறது. முன்பக்கப் பொருள் தெளிவாகவும், உங்கள் பின்னணிப் படம் மங்கலாக இடதுபுறம் ஒடுங்கியும் இருப்பதால், பின்னணியில் இருக்கும் நபர் அல்லது பொருள் முன்பக்க சூழ்நிலையால் நசுக்கப்பட்டு, ஆதரவற்ற நிலையில் இருப்பதை இது உணர்த்துகிறது.";
        }
        else if (panIndex == 0 && heightIndex == 2 && focusIndex == 1) {
            vibeEn = "ISOLATION & DESPAIR";
            vibeTa = "தனிமை / அவநம்பிக்கை மற்றும் ஏமாற்றம்";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Left-aligned.\n" +
                    "• Camera Height: High angle looking down.\n" +
                    "• Focus Pull: Focused on the character in the background, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "A high-angle shot makes the character look helpless and small. By placing them on the left third with zero looking room and focusing sharply on their face, the camera captures raw vulnerability and despair. They cannot look ahead (trapped by the left edge) and are diminished by the high camera height. It conveys absolute loneliness, defeat, or grief.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Left-aligned.\n" +
                    "• Camera Height: High angle looking down.\n" +
                    "• Focus Pull: Focused on your custom background photo, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "Looking down at your custom subject on the left third with sharp focus. The high angle emphasizes their vulnerability and insignificance, while the lack of screen space ahead symbolizes their lack of hope or direction.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: கதாபாத்திரம் இடதுபுறம் ஒடுங்கியுள்ளார்.\n" +
                    "• கேமரா உயரம்: உயர் கோணத்தில் மேலிருந்து கீழ் பார்க்கிறது.\n" +
                    "• ஃபோகஸ்: பின்னால் உள்ள கதாபாத்திரம் தெளிவாகவும், முன்பக்கப் பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இந்த உயர் கோணம் கதாபாத்திரத்தின் பலவீனத்தையும் ஏமாற்றத்தையும் அப்பட்டமாகக் காட்டுகிறது. அவர் இடதுபுறம் முடங்கியிருப்பதால் அவருக்கு எந்த வழியும் இல்லை என்பது போலவும், கேமரா அவரை மேலிருந்து பார்ப்பதால் அவர் தனிமையில் தவிப்பது போலவும் காட்சி உள்ளது. இது துக்கம் அல்லது பெரும் தோல்வியை சித்தரிக்கப் பயன்படுகிறது.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: இடதுபுற சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: உயர் கோணம்.\n" +
                    "• ஃபோகஸ்: நீங்கள் அப்லோட் செய்த பின்னணி படம் தெளிவாகவும், முன்பக்க பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இந்த கேமரா கோணம் உங்கள் பின்னணிப் படத்தில் உள்ள கதாபாத்திரத்தை மிகவும் பலவீனமாகக் காட்டுகிறது. அவர் இடப்புறம் பார்க்க இடமில்லாமல் முடக்கப்பட்டிருப்பதால், தப்பிக்க வழியில்லாத ஒரு பெரும் விரக்தியையோ அல்லது தனிமையையோ இந்த காட்சி நேயர்களுக்குப் புரிய வைக்கிறது.";
        }
        
        else if (panIndex == 1 && heightIndex == 0 && focusIndex == 0) {
            vibeEn = "SYMMETRICAL REVELATION";
            vibeTa = "சீர்மையான வெளிப்பாடு / குறியீடு";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Centered composition.\n" +
                    "• Camera Height: Low angle looking up.\n" +
                    "• Focus Pull: Focused on the foreground clipboard, blurring the character.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "A low-angle centered shot creates formal structure and importance. However, because the camera focus is on the foreground clipboard rather than the character, it creates a stylized visual riddle. The document in the center represents a critical turning point or secret that directly affects the blurred figure behind it, making the audience focus on the paper first.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Centered.\n" +
                    "• Camera Height: Low angle looking up.\n" +
                    "• Focus Pull: Focused on the foreground prop, blurring your custom background photo.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "A formal, centered low-angle frame focusing on the foreground. By keeping the background blurred, the composition forces the viewer to confront the foreground element as a grand obstacle or symbol that directly overshadows your custom subject.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: கதாபாத்திரம் திரையின் நடுவில் உள்ளார்.\n" +
                    "• கேமரா உயரம்: கீழ் கோணத்தில் (Low Angle) உள்ளது.\n" +
                    "• ஃபோகஸ்: முன்பக்க கோப்பு தெளிவாகவும், பின்னால் உள்ள நபர் மங்கலாகவும் உள்ளனர்.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "மையச் சீரமைப்பு காட்சிக்கு ஒரு கம்பீரமான அமைப்பைத் தருகிறது. ஆனால், ஃபோகஸ் முன்பக்கம் உள்ள கோப்பில் இருப்பதால், கதையின் முக்கிய திருப்பம் அந்த கோப்பில்தான் உள்ளது என்பதை நேயர்கள் உணர்வார்கள். பின்னால் உள்ள நபர் மங்கலாக இருந்தாலும் நடுவில் இருப்பதால், அவருக்கும் இந்தக் கோப்பிற்கும் நெருங்கிய தொடர்பு உள்ளது என்பதை அறியலாம்.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: மையச் சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: லோ ஆங்கிள்.\n" +
                    "• ஃபோகஸ்: முன்பக்க பொருள் தெளிவாகவும், பின்னணிப் படம் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இந்த கீழ் கோண மையச் சீரமைப்பு காட்சியை மிகவும் கலைநயத்துடன் காட்டுகிறது. முன்பக்கப் பொருள் மையமாகத் தெரிவதால், அது ஏதோ ஒரு மாபெரும் விதியையோ அல்லது முடிவையோ குறிக்கிறது. பின்னணியில் உங்கள் அப்லோட் செய்த படம் மங்கலாக இருந்தாலும், அதுவே இந்த காட்சியின் ஆணிவேராக அமைகிறது.";
        }
        else if (panIndex == 1 && heightIndex == 0 && focusIndex == 1) {
            vibeEn = "HEROIC MAJESTY / ABSOLUTE POWER";
            vibeTa = "வீர கம்பீரம் / உச்ச அதிகாரம்";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Centered composition.\n" +
                    "• Camera Height: Low angle looking up.\n" +
                    "• Focus Pull: Focused on the character in the background, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "This is the classic 'Hero Shot' or 'Power Pose.' Looking up at a centered character makes them appear physically larger, highly stable, and imposing. Because they are focused sharply and placed right in the center, they demand undivided attention. Directors like Tarantino or Kubrick use this to establish characters with absolute control, authority, or villainous threat.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Centered.\n" +
                    "• Camera Height: Low angle looking up.\n" +
                    "• Focus Pull: Focused on your custom background photo, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "This creates a powerful cinematic portrait of your uploaded subject. The low angle establishes majesty and strength, while the central placement commands immediate attention, positioning your subject as the absolute anchor of the scene.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: கதாபாத்திரம் நடுவில் உள்ளார்.\n" +
                    "• கேமரா உயரம்: கீழ் கோணத்தில் இருந்து மேல் நோக்கி பார்க்கிறது.\n" +
                    "• ஃபோகஸ்: பின்னால் உள்ள கதாபாத்திரம் தெளிவாகவும், முன்பக்கப் பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இது ஒரு உன்னதமான 'ஹீரோ ஷாட்' (Hero Shot). கீழ் கோணம் கதாபாத்திரத்திற்கு அசாத்திய வலிமையைத் தருகிறது, மையச் சீரமைப்பு அவர் மீது நேயர்களின் முழு கவனத்தையும் குவிக்கிறது. அவர் எதற்கும் அஞ்சாத கம்பீரமான நிலையில் இருக்கிறார் என்பதை இது காட்டுகிறது. தராண்டினோ போன்ற இயக்குநர்கள் கதாபாத்திரத்தின் மாபெரும் எழுச்சியைக் காட்ட இதை பயன்படுத்துவார்கள்.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: மையச் சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: லோ ஆங்கிள்.\n" +
                    "• ஃபோகஸ்: நீங்கள் அப்லோட் செய்த பின்னணி படம் தெளிவாகவும், முன்பக்க பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "உங்கள் பின்னணிப் படத்திற்கு இந்த அமைப்பு ஒரு மாபெரும் கம்பீரத்தையும் வலிமையையும் தருகிறது. காட்சி நடுவில் சீரமைக்கப்பட்டிருப்பதால், உங்கள் படத்தில் உள்ள நபர் அல்லது பொருள் காட்சியின் மாபெரும் சக்தியாக சித்தரிக்கப்படுகிறது. இது ஒரு தலைவனின் வருகையையோ அல்லது ஒரு அதிகாரத்தின் வெளிப்பாட்டையோ காட்ட உதவும்.";
        }
        else if (panIndex == 1 && heightIndex == 1 && focusIndex == 0) {
            vibeEn = "DIRECT CONTEXT";
            vibeTa = "நேரடிச் சூழல் / சாட்சியம்";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Centered composition.\n" +
                    "• Camera Height: Eye-level (neutral view).\n" +
                    "• Focus Pull: Focused on the foreground clipboard, blurring the character.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "At eye-level, the frame feels natural and honest. Centering the frame creates a direct relationship between the foreground prop and the viewer. Since the focus is on the clipboard, the viewer is forced to digest its contents first, keeping the character's reaction as a secondary, blurred element of anticipation.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Centered.\n" +
                    "• Camera Height: Eye-level.\n" +
                    "• Focus Pull: Focused on the foreground prop, blurring your custom background photo.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "A centered eye-level view focused on the foreground. This provides a balanced, realistic view where the foreground object acts as the primary point of interest, while your custom uploaded scene sits in symmetrical anticipation in the background.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: மையச் சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: நேராக கண் மட்டத்தில் உள்ளது.\n" +
                    "• ஃபோகஸ்: முன்பக்கக் கோப்பு தெளிவாகவும், பின்னால் உள்ள நபர் மங்கலாகவும் உள்ளார்.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "கண் மட்ட கேமரா காட்சிக்கு ஒரு இயல்பான தன்மையைத் தருகிறது. ஃபோகஸ் முன்பக்க கோப்பில் இருப்பதால், நேயர்கள் அந்தக் கோப்பில் என்ன எழுதப்பட்டுள்ளது என்பதை முதலில் கவனிப்பார்கள். பின்னால் உள்ள நபர் மங்கலாக இருந்தாலும் நடுவில் இருப்பதால், அவர் நேயர்களின் அடுத்தகட்ட எதிர்பார்ப்பை அதிகரிக்கிறார்.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: மையச் சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: கண் மட்டம்.\n" +
                    "• ஃபோகஸ்: முன்பக்க பொருள் தெளிவாகவும், பின்னணிப் படம் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இது ஒரு சீரான, இயல்பான காட்சியாகும். முன்பக்கப் பொருள் மையமாகத் தெரிவதால் நேயர்கள் அதை முதலில் கவனித்துவிட்டு, பின்னணியில் மங்கலாக இருக்கும் உங்கள் அப்லோட் செய்த படத்தின் சூழலை அதனுடன் ஒப்பிட்டுப் புரிந்து கொள்வார்கள்.";
        }
        else if (panIndex == 1 && heightIndex == 1 && focusIndex == 1) {
            vibeEn = "INTIMATE CONFRONTATION";
            vibeTa = "நேரடித் தொடர்பு / ஆழமான உரையாடல்";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Centered composition.\n" +
                    "• Camera Height: Eye-level (neutral view).\n" +
                    "• Focus Pull: Focused on the character in the background, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "By placing the camera at eye-level and centering the character in sharp focus, we establish direct, intense empathy. There are no power angles or framing biases. The audience is invited to look directly into the character's eyes to feel their genuine emotion, honesty, or deep distress without any distractions.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Centered.\n" +
                    "• Camera Height: Eye-level.\n" +
                    "• Focus Pull: Focused on your custom background photo, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "An intimate, centered eye-level view focusing on your uploaded subject. This creates a direct connection, inviting the audience to engage deeply with the emotional core of your custom scene.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: கதாபாத்திரம் மையத்தில் உள்ளார்.\n" +
                    "• கேமரா உயரம்: நேராக கண் மட்டத்தில் உள்ளது.\n" +
                    "• ஃபோகஸ்: பின்னால் உள்ள கதாபாத்திரம் தெளிவாகவும், முன்பக்கப் பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "கேமரா நேராக கண் மட்டத்திலும், கதாபாத்திரம் நடுவிலும் இருப்பதால் நேயர்களுக்கு அவரோடு ஒரு நேரடித் தொடர்பு ஏற்படுகிறது. எந்தவொரு ஒளிவுமறைவும் இல்லாமல், கதாபாத்திரத்தின் உண்மையான உணர்ச்சிகளையும், அவரது கண்களில் உள்ள தேடலையும் நேயர்கள் ஆழமாகப் புரிந்துகொள்ள இந்த ஷாட் உதவும்.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: மையச் சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: கண் மட்டம்.\n" +
                    "• ஃபோகஸ்: நீங்கள் அப்லோட் செய்த பின்னணி படம் தெளிவாகவும், முன்பக்க பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இந்தக் காட்சி உங்கள் அப்லோட் செய்த படத்திற்கு ஒரு உன்னதமான சமநிலையைத் தருகிறது. கண் மட்டமும், மையச் சீரமைப்பும் ஒன்று சேர்வதால், நேயர்கள் உங்கள் படத்தின் மையப் பொருளோடு நேரடியாக ஒன்றிணைந்து அதன் உணர்ச்சியை உள்வாங்கிக் கொள்வார்கள்.";
        }
        else if (panIndex == 1 && heightIndex == 2 && focusIndex == 0) {
            vibeEn = "RITUALISTIC FATE";
            vibeTa = "விதியின் தீர்ப்பு / பலவீனம்";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Centered composition.\n" +
                    "• Camera Height: High angle looking down.\n" +
                    "• Focus Pull: Focused on the foreground clipboard, blurring the character.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "Looking down from a high angle diminishes the character's status. Because the shot is centered and focused on the foreground clipboard, it feels highly calculated. It suggests that the character's path or judgment is already set in stone by the document, and they are completely powerless to change it.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Centered.\n" +
                    "• Camera Height: High angle looking down.\n" +
                    "• Focus Pull: Focused on the foreground prop, blurring your custom background photo.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "Looking down at a centered scene focused on the foreground. The high angle diminishes the subject, while the centered composition makes the scene feel very deliberate, implying that your custom subject is trapped under an overarching decree.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: மையச் சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: உயர் கோணத்தில் மேலிருந்து கீழ் பார்க்கிறது.\n" +
                    "• ஃபோகஸ்: முன்பக்கக் கோப்பு தெளிவாகவும், பின்னால் உள்ள நபர் மங்கலாகவும் உள்ளார்.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "உயர் கோணம் கதாபாத்திரத்தின் பலவீனத்தைக் காட்டுகிறது. அதுவும் காட்சி மையமாக அமைந்து, ஃபோகஸ் முன்பக்க கோப்பில் இருப்பதால், அந்த நபரின் தலைவிதி அந்தக் கோப்பின் மூலம் ஏற்கனவே தீர்மானிக்கப்பட்டுவிட்டது என்பதை உணர்த்துகிறது. அவர் தனக்கு வரவிருக்கும் தீர்ப்பை மாற்றுவதற்கு வழியின்றி தவிக்கிறார்.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: மையச் சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: உயர் கோணம்.\n" +
                    "• ஃபோகஸ்: முன்பக்க பொருள் தெளிவாகவும், பின்னணிப் படம் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "மேலிருந்து பார்க்கும் உயர் கோணமும், மையச் சீரமைப்பும் உங்கள் பின்னணிப் படத்திற்கு ஒரு ஒடுக்கப்பட்ட நிலையைத் தருகிறது. முன்பக்கப் பொருள் தெளிவாகத் தெரிவதால், அது உங்கள் பின்னணிப் பொருளின் மீது சுமத்தப்பட்ட ஒரு கட்டாய விதியையோ அல்லது தீர்ப்பையோ குறிக்கிறது.";
        }
        else if (panIndex == 1 && heightIndex == 2 && focusIndex == 1) {
            vibeEn = "COMPASSIONATE VULNERABILITY";
            vibeTa = "பரிதாபகரமான நிலை / பரிவு";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Centered composition.\n" +
                    "• Camera Height: High angle looking down.\n" +
                    "• Focus Pull: Focused on the character in the background, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "A high angle looking down centered directly on the character. The high angle makes the character look small and vulnerable, inviting sympathy. However, because they are centered, the audience's attention is entirely locked onto their grief or defeat. It is a powerful setup to make the audience feel deep empathy for a suffering protagonist.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Centered.\n" +
                    "• Camera Height: High angle looking down.\n" +
                    "• Focus Pull: Focused on your custom background photo, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "Looking down at your custom subject centered in the frame. The high angle diminishes them, highlighting vulnerability, while the center alignment locks the audience's focus onto their plight, inviting deep compassion.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: கதாபாத்திரம் நடுவில் உள்ளார்.\n" +
                    "• கேமரா உயரம்: உயர் கோணத்தில் மேலிருந்து கீழ் பார்க்கிறது.\n" +
                    "• ஃபோகஸ்: பின்னால் உள்ள கதாபாத்திரம் தெளிவாகவும், முன்பக்கப் பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இந்த உயர் கோணம் கதாபாத்திரத்தை மிகவும் பலவீனமானவராகக் காட்டினாலும், அவர் நடுவில் இருப்பதால் நேயர்களின் முழு கவனமும் அவர் மீதே இருக்கும். நேயர்களுக்கு அவர் மீது ஒரு பரிதாப உணர்வையும், அவரது துயரத்தில் பங்கெடுக்கும் உணர்வையும் இந்த ஷாட் மிக நேர்த்தியாகக் கொடுக்கும்.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: மையச் சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: உயர் கோணம்.\n" +
                    "• ஃபோகஸ்: நீங்கள் அப்லோட் செய்த பின்னணி படம் தெளிவாகவும், முன்பக்க பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இந்தக் கோணம் உங்கள் பின்னணிப் படத்தில் இருக்கும் முக்கியப் பொருளை மிகவும் எளியதாகவும் பலவீனமாகவும் காட்டும். ஆனால், அது மையமாக இருப்பதால் நேயர்களின் கவனம் சிதறாமல், அந்தப் பொருளின் மீது ஒரு இரக்க உணர்வை அல்லது பரிவை ஏற்படுத்தும்.";
        }
        
        else if (panIndex == 2 && heightIndex == 0 && focusIndex == 0) {
            vibeEn = "LOOMING DECISION";
            vibeTa = "எதிர்வரும் சவால் / முக்கியமான முடிவு";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Right-aligned composition.\n" +
                    "• Camera Height: Low angle looking up.\n" +
                    "• Focus Pull: Focused on the foreground clipboard, blurring the character.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "The character is placed on the right third, looking left. This leaves a vast amount of 'looking room' (empty space) on the left side of the screen. By focusing on the foreground clipboard, the camera suggests a looming decision or challenge that lies ahead of the character. The low angle grants them the strength to face it, but the blurred background character shows they are currently in hesitation.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Right-aligned.\n" +
                    "• Camera Height: Low angle looking up.\n" +
                    "• Focus Pull: Focused on the foreground prop, blurring your custom background photo.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "Low angle, right-aligned composition focused on the foreground. The ample empty space on the left suggests a path or looming choice that lies ahead of your custom subject, who remains blurred in the background.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: கதாபாத்திரம் வலதுபுறத்தில் உள்ளார்.\n" +
                    "• கேமரா உயரம்: கீழ் கோணத்தில் (Low Angle) உள்ளது.\n" +
                    "• ஃபோகஸ்: முன்பக்கக் கோப்பு தெளிவாகவும், பின்னால் உள்ள நபர் மங்கலாகவும் உள்ளார்.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "கதாபாத்திரம் வலதுபுறம் இருப்பதால் அவருக்கு இடதுபுறத்தில் நிறைய இடவெளி (Looking Room) உள்ளது. லோ ஆங்கிள் அவருக்கு சவால்களை எதிர்கொள்ளும் சக்தியைத் தருகிறது. ஆனால், ஃபோகஸ் முன்பக்க கோப்பில் இருப்பதால், அவர் தனது எதிர்காலத்திற்காக ஒரு முக்கியமான முடிவை எடுக்க வேண்டிய கட்டாயத்தில் உள்ளார் என்பதை இது காட்டுகிறது.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: வலதுபுற சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: லோ ஆங்கிள்.\n" +
                    "• ஃபோகஸ்: முன்பக்க பொருள் தெளிவாகவும், பின்னணிப் படம் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "கீழ் கோணத்தில் வலதுபுறமாக அப்லோட் செய்யப்பட்ட படம் நகர்ந்துள்ளது. இதனால் இடப்பக்கம் உள்ள பெரிய திறந்தவெளி, உங்கள் பின்னணிப் பொருளின் எதிர்கால சவால்களையோ அல்லது அவர்கள் கடக்க வேண்டிய பாதையையோ குறிக்கிறது. முன்பக்கப் பொருள் அதற்கு விடையாக அமைகிறது.";
        }
        else if (panIndex == 2 && heightIndex == 0 && focusIndex == 1) {
            vibeEn = "PROGRESSIVE POWER / DETERMINATION";
            vibeTa = "முன்னேற்றப் பாதை / அசைக்க முடியாத நம்பிக்கை";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Right-aligned composition.\n" +
                    "• Camera Height: Low angle looking up.\n" +
                    "• Focus Pull: Focused on the character in the background, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "Looking up at a character on the right third of the screen with ample looking room to the left. The low angle communicates power and confidence. Because they have plenty of room to look ahead (to the left), they feel active, determined, and forward-looking. This is a classic composition for a hero embarking on a journey or a character who has found resolve.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Right-aligned.\n" +
                    "• Camera Height: Low angle looking up.\n" +
                    "• Focus Pull: Focused on your custom background photo, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "This composition communicates determination. The low angle gives your custom subject authority, while the wide space ahead of them (left side) suggests they are focused on their goals or looking toward the future.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: கதாபாத்திரம் வலதுபுறத்தில் அமர்ந்துள்ளார்.\n" +
                    "• கேமரா உயரம்: கீழ் கோணத்தில் இருந்து மேல் நோக்கி பார்க்கிறது.\n" +
                    "• ஃபோகஸ்: பின்னால் உள்ள கதாபாத்திரம் தெளிவாகவும், முன்பக்கப் பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "கீழ் கோணம் கதாபாத்திரத்திற்கு அசைக்க முடியாத வலிமையைத் தருகிறது. அவர் வலதுபுறத்தில் இருந்து இடதுபுறம் பார்ப்பதால், அவருக்கு முன்னால் இருக்கும் தாராளமான இடம் அவர் தனது இலக்கை நோக்கி உறுதியுடன் பயணிக்கத் தயாராக உள்ளார் என்பதை உணர்த்துகிறது. இது ஒரு கதாநாயகனின் உத்வேகத்தைக் காட்ட ஏற்றது.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: வலதுபுற சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: லோ ஆங்கிள்.\n" +
                    "• ஃபோகஸ்: நீங்கள் அப்லோட் செய்த பின்னணி படம் தெளிவாகவும், முன்பக்க பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "கீழ் கோணம் உங்கள் அப்லோட் செய்த படத்திற்கு ஒரு கம்பீரமான வலிமையைத் தருகிறது. படம் வலப்பக்கம் அமைந்து இடப்பக்கம் பெரிய திறந்தவெளியை நோக்கிப் பார்ப்பதால், அது ஒரு இலக்கையோ அல்லது வெற்றியை நோக்கிய பயணத்தையோ குறிக்கிறது.";
        }
        else if (panIndex == 2 && heightIndex == 1 && focusIndex == 0) {
            vibeEn = "OBSERVATIONAL DISCOVERY";
            vibeTa = "கவனிப்பு / உண்மையை கண்டறிதல்";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Right-aligned composition.\n" +
                    "• Camera Height: Eye-level (neutral view).\n" +
                    "• Focus Pull: Focused on the foreground clipboard, blurring the character.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "At eye-level, the camera behaves like a third-person observer. Placing the character on the right side and focusing on the foreground clipboard creates a natural narrative flow. The audience reads or examines the foreground prop first, and then traces their eyes to the blurred character in the background, mirroring the act of making a connection.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Right-aligned.\n" +
                    "• Camera Height: Eye-level.\n" +
                    "• Focus Pull: Focused on the foreground prop, blurring your custom background photo.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "An eye-level view focused on the foreground on the right. This composition encourages the viewer to observe the foreground object as an entry point, and then connect it logically to your custom background scene.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: கதாபாத்திரம் வலதுபுறம் உள்ளார்.\n" +
                    "• கேமரா உயரம்: கண் மட்டத்தில் உள்ளது.\n" +
                    "• ஃபோகஸ்: முன்பக்கக் கோப்பு தெளிவாகவும், பின்னால் உள்ள நபர் மங்கலாகவும் உள்ளார்.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "கண் மட்டக் காட்சி நேயர்களை ஒரு சாதாரண பார்வையாளராக மாற்றுகிறது. நேயர்கள் முதலில் முன்பக்கக் கோப்பை கவனித்துவிட்டு, பின்னர் வலதுபுறம் மங்கலாக இருக்கும் கதாபாத்திரத்தை பார்க்கிறார்கள். இதன் மூலம் கோப்பிற்கும் அந்த நபருக்கும் உள்ள தொடர்பை நேயர்கள் தங்களின் கவனிப்பு மூலம் கண்டறிகிறார்கள்.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: வலதுபுற சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: கண் மட்டம்.\n" +
                    "• ஃபோகஸ்: முன்பக்க பொருள் தெளிவாகவும், பின்னணிப் படம் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இது ஒரு சீரான கவனிப்பு காட்சியாகும். நேயர்கள் முதலில் முன்பக்க பொருளைப் பார்த்துவிட்டு, பின்னர் வலதுபுறம் மங்கலாகத் தெரியும் உங்கள் அப்லோட் செய்த படத்தைப் பார்த்து இரண்டிற்கும் உள்ள உறவை எளிதாகப் புரிந்து கொள்ள வழிவகுக்கிறது.";
        }
        else if (panIndex == 2 && heightIndex == 1 && focusIndex == 1) {
            vibeEn = "BALANCE & PURPOSE";
            vibeTa = "சமநிலை / நிதானமான உரையாடல்";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Right-aligned composition.\n" +
                    "• Camera Height: Eye-level (neutral view).\n" +
                    "• Focus Pull: Focused on the character in the background, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "This is the most standard, comfortable composition in classical filmmaking. By placing the character on the right third looking left at eye-level, the frame feels perfectly balanced, stable, and natural. The audience feels direct connection without any dramatic pressure, making it ideal for normal dialogue, exposition, or calm reflection.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Right-aligned.\n" +
                    "• Camera Height: Eye-level.\n" +
                    "• Focus Pull: Focused on your custom background photo, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "This is the standard rule-of-thirds composition. By placing your custom subject on the right looking left at eye-level, you create a visual symmetry that feels balanced, peaceful, and professional.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: கதாபாத்திரம் வலதுபுறத்தில் உள்ளார்.\n" +
                    "• கேமரா உயரம்: கண் மட்டத்தில் உள்ளது.\n" +
                    "• ஃபோகஸ்: பின்னால் உள்ள கதாபாத்திரம் தெளிவாகவும், முன்பக்கப் பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இது திரைப்படங்களில் பயன்படுத்தப்படும் மிகவும் பொதுவான மற்றும் இயல்பான ஷாட் ஆகும் (Rule of Thirds). கதாபாத்திரம் வலப்பக்கம் அமர்ந்து இடப்பக்கம் பார்ப்பது நேயர்களின் கண்களுக்கு ஒரு சுகமான சமநிலையைத் தருகிறது. எந்தவொரு கூடுதல் அழுத்தமும் இல்லாமல், ஒரு சாதாரண உரையாடலையோ அல்லது சிந்தனையையோ காட்ட இது பயன்படுகிறது.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: வலதுபுற சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: கண் மட்டம்.\n" +
                    "• ஃபோகஸ்: நீங்கள் அப்லோட் செய்த பின்னணி படம் தெளிவாகவும், முன்பக்க பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "திரைப்பட கலையின் மிக முக்கியமான மூன்றில் ஒரு பங்கு விதியின்படி (Rule of Thirds) இந்த ஷாட் அமைந்துள்ளது. இது உங்கள் அப்லோட் செய்த படத்திற்கு ஒரு அழகான சமநிலையையும், தொழில்முறை நேர்த்தியையும் தருகிறது.";
        }
        else if (panIndex == 2 && heightIndex == 2 && focusIndex == 0) {
            vibeEn = "SUBMISSIVE RESIGNATION";
            vibeTa = "தோல்வியை ஒப்புக்கொள்ளுதல் / நிராசை";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Right-aligned composition.\n" +
                    "• Camera Height: High angle looking down.\n" +
                    "• Focus Pull: Focused on the foreground clipboard, blurring the character.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "The high angle diminishes the character's presence. Placing them on the right third focused on the foreground clipboard suggests they are resigning to the facts. The blurred character behind has given up trying to fight the document or reality, and the open space on the left represents their empty opportunities.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Right-aligned.\n" +
                    "• Camera Height: High angle looking down.\n" +
                    "• Focus Pull: Focused on the foreground prop, blurring your custom background photo.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "Looking down from a high angle at a right-aligned scene. Focusing on the foreground while leaving your custom background scene blurred in a corner implies that your subject is submissive and awaiting their fate from the foreground elements.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: கதாபாத்திரம் வலதுபுறத்தில் உள்ளார்.\n" +
                    "• கேமரா உயரம்: உயர் கோணத்தில் மேலிருந்து கீழ் பார்க்கிறது.\n" +
                    "• ஃபோகஸ்: முன்பக்கக் கோப்பு தெளிவாகவும், பின்னால் உள்ள நபர் மங்கலாகவும் உள்ளார்.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "உயர் கோணம் கதாபாத்திரத்தின் பலவீனத்தைக் காட்டுகிறது. வலதுபுறத்தில் இருக்கும் அவர் முன்பக்க கோப்பை நோக்கி இருப்பதால், அவர் தனது தோல்வியை ஒப்புக்கொண்டுவிட்டார் என்பதை இது காட்டுகிறது. இடதுபுறத்தில் உள்ள வெற்று இடம் அவர் தப்பிக்க இருந்த வாய்ப்புகள் அனைத்தும் கைநழுவிப் போய்விட்டன என்பதைக் குறிக்கிறது.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: வலதுபுற சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: உயர் கோணம்.\n" +
                    "• ஃபோகஸ்: முன்பக்க பொருள் தெளிவாகவும், பின்னணிப் படம் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "உயர் கோணமும் வலதுபுற சீரமைப்பும் உங்கள் பின்னணிப் படத்தில் உள்ள கதாபாத்திரத்தை மிகவும் ஒடுக்கப்பட்டதாகக் காட்டுகிறது. முன்பக்கப் பொருள் தெளிவாகத் தெரிவதால், பின்னணியில் இருக்கும் உங்கள் படம் அந்தப் பொருளின் தீர்ப்பிற்கு அல்லது சூழ்நிலைக்கு கட்டுப்பட்டுவிட்டது என்பதை உணர்த்துகிறது.";
        }
        else if (panIndex == 2 && heightIndex == 2 && focusIndex == 1) {
            vibeEn = "LONELY RETREAT / ESCAPE";
            vibeTa = "தனிமைப் பாதை / மீள்வதற்கான முயற்சி";
            
            descEnPreset = "HOW IT WORKS:\n" +
                    "• Camera Pan: Right-aligned composition.\n" +
                    "• Camera Height: High angle looking down.\n" +
                    "• Focus Pull: Focused on the character in the background, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "A high angle looking down at a character on the right third of the screen. The high angle makes them look small, weak, or grief-stricken. However, because there is a vast amount of empty space to their left, it suggests there is a path or hope for escape or future change, even if they are currently overwhelmed. It is a shot of melancholy but with potential.";
            
            descEnCustom = "HOW IT WORKS:\n" +
                    "• Camera Pan: Right-aligned.\n" +
                    "• Camera Height: High angle looking down.\n" +
                    "• Focus Pull: Focused on your custom background photo, blurring the foreground.\n\n" +
                    "VISUAL PSYCHOLOGY:\n" +
                    "This high-angle focus on your custom subject conveys vulnerability. However, the empty space to their left indicates that a path for escape or a future direction is open, bringing a touch of hope to an otherwise melancholic frame.";

            descTaPreset = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: கதாபாத்திரம் வலதுபுறத்தில் உள்ளார்.\n" +
                    "• கேமரா உயரம்: உயர் கோணத்தில் மேலிருந்து கீழ் பார்க்கிறது.\n" +
                    "• ஃபோகஸ்: பின்னால் உள்ள கதாபாத்திரம் தெளிவாகவும், முன்பக்கப் பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "இந்த உயர் கோணம் கதாபாத்திரத்தின் பலவீனத்தைக் காட்டினாலும், அவருக்கும் இடதுபுறத்தில் இருக்கும் தாராளமான இடம் அவர் இந்த இக்கட்டான சூழ்நிலையிலிருந்து மீண்டு வருவதற்கு ஒரு வாய்ப்பு உள்ளது என்பதை உணர்த்துகிறது. அவர் தற்போது சோகத்தில் இருந்தாலும், அதிலிருந்து விடுபட ஒரு நீண்ட பாதை காத்திருக்கிறது.";

            descTaCustom = "வேலை செய்யும் முறை:\n" +
                    "• கேமரா பேன்: வலதுபுற சீரமைப்பு.\n" +
                    "• கேமரா உயரம்: உயர் கோணம்.\n" +
                    "• ஃபோகஸ்: நீங்கள் அப்லோட் செய்த பின்னணி படம் தெளிவாகவும், முன்பக்க பொருள் மங்கலாகவும் உள்ளது.\n\n" +
                    "காட்சி உளவியல்:\n" +
                    "உயர் கோணம் உங்கள் பின்னணிப் படத்திற்கு ஒரு சோகமான அல்லது பலவீனமான தன்மையைத் தருகிறது. ஆனால், இடப்பக்கத்தில் உள்ள பெரிய திறந்தவெளி, இந்த இக்கட்டான சூழ்நிலையிலிருந்து தப்பிப்பதற்கும் அல்லது எதிர்காலத்தில் மாற்றங்களை ஏற்படுத்துவதற்கும் இன்னும் வழி இருக்கிறது என்பதைக் காட்டுகிறது.";
        }

        return new SandboxContent(titleEn, titleTa, vibeEn, vibeTa,
                descEnPreset, descEnCustom, descTaPreset, descTaCustom);
    }
}
