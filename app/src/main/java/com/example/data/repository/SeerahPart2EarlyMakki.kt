package com.example.data.repository

import com.example.data.model.ArabicQuote
import com.example.data.model.BookPage
import com.example.data.model.BookPart
import com.example.data.model.SeerahChapter

object SeerahPart2EarlyMakki {

    val chapter5 = SeerahChapter(
        id = 5,
        part = BookPart.MAKKI_DAUR,
        titleUrdu = "Ghar-e-Hira Mein Nuzool-e-Wahi Aur Khufya Dawat",
        titleEnglish = "The First Revelation & Secret Preaching",
        era = "Makki Daur",
        hijriPeriod = "1–3 Nabawi",
        summaryUrdu = "Ghar-e-Hira mein ibadat aur pehli wahi 'Iqra', Hazrat Khadijah R.A aur Waraqah bin Naufal ki tasdeeq, aur teen saala khufya dawat-o-tarbiyat.",
        pages = listOf(
            BookPage(
                pageNumber = 1,
                titleUrdu = "Khalwat-e-Hira Aur Pehli Wahi 'Iqra'",
                titleEnglish = "Cave of Hira & The First Revelation",
                contentUrdu = """Jab Nabi-e-Kareem ﷺ ki umr chaalees (40) saal ke qareeb pohanchi toh Aap ﷺ ke dil mein tanhai aur Allah ke zikr ki talab badh gayi. Makkah ki shor-o-ghul aur but-parasti wali zindagi se door, Aap ﷺ sattu aur paani le kar Koh-e-Noor par waqay 'Ghar-e-Hira' mein tashreef le jaatay aur kai kai din wahan ghaur-o-fikr aur ibadat mein guzartay. Isi dauran sacchay khwabon ka silsila shuru hua; Aap ﷺ jo kuch khwab mein dekhte, woh subah ki roshni ki tarah sach ho jata.

Ramadan-ul-Mubarak ke paak maheenay mein jab Aap ﷺ Ghar-e-Hira mein ibadat mein masroof thay, achanak Allah ka muqarrab farishta Hazrat Jibreel (Alaihis Salam) tashreef laya aur Aap ﷺ se kaha: 'Iqra!' (Padho!). Rasoolullah ﷺ ne farmaya: 'Main padha hua nahi hoon.' Farishtay ne Aap ﷺ ko seenay se laga kar zor se bheencha, phir chhorr kar kaha: 'Padho!' Doosri baar bhi Aap ﷺ ne wahi jawab diya. Teesri martaba Jibreel (A.S) ne dubara bheencha aur phir Surah Al-Alaq ki ibtedai aayaat nazil farmaeen.

Yeh aasmaani paigham insani tareekh ka sab se azeem inqilab tha, jis ki pehli pukaar hi 'Padho' aur 'Ilm' ke naam se hui. Wahi ka bojh itna shaded tha ke Nabi-e-Kareem ﷺ ka dil kaanp raha tha aur aap tezi se apnay ghar ki taraf rawana hue. Ghar dakhil ho kar Hazrat Khadijah (R.A) se farmaya: 'Zammilooni! Zammilooni!' (Mujhe chaadar udha do! Mujhe kambal udha do!).""",
                contentEnglish = """Approaching forty years of age, Muhammad ﷺ sought solitude in the Cave of Hira atop Jabal al-Noor, dedicating days to contemplation and worship. True visions began manifesting like bright dawn. During Ramadan, Angel Gabriel appeared commanding: 'Read!' The Prophet replied, 'I cannot read.' After embracing him firmly three times, Gabriel revealed the opening verses of Surah al-'Alaq—forever crowning knowledge and guidance as Islam's dawn. Trembling under the majesty of revelation, he hurried home pleading to Khadijah, 'Cover me! Cover me!'""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "اقْرَأْ بِاسْمِ رَبِّكَ الَّذِي خَلَقَ ۝ خَلَقَ الْإِنسَانَ مِنْ عَلَقٍ ۝ اقْرَأْ وَرَبُّكَ الْأَكْرَمُ",
                        romanUrduTranslation = "Padhiye apnay Rab ke naam ke saath jisne paida kiya. Usne insaan ko jamay hue khoon ke lothray se banaya. Padhiye aur aap ka Rab sab se bada kareem hai.",
                        englishTranslation = "Read in the name of your Lord who created—created man from a clinging clot. Read, and your Lord is the Most Generous.",
                        reference = "Surah Al-'Alaq 96:1-3",
                        transliteration = "Iqra' bismi Rabbikallazee khalaq, khalaqal insaana min 'alaq, iqra' wa Rabbukal akram."
                    )
                ),
                reflectionUrdu = "Islam ki ibtedai pukaar ilm, tehqeeq aur Allah ke naam se seekhne par hai; asli izzat aur roshni wahi ke ilm se milti hai."
            ),
            BookPage(
                pageNumber = 2,
                titleUrdu = "Hazrat Khadijah (R.A) Ki Tasalli Aur Waraqah Bin Naufal",
                titleEnglish = "Comfort of Khadijah & Confirmation of Waraqah",
                contentUrdu = """Jab Nabi-e-Kareem ﷺ ne ghabrahat ke aalam mein Ghar-e-Hira ka poora waqia sunaya aur farmaya ke mujhe apni jaan ka khatra mehsoos hua, toh Umm-ul-Mu'mineen Hazrat Khadijah (Razi Allahu Anha) ne be-misaal aqlmandi aur wafaadari se Aap ﷺ ko tasalli di. Unhone woh tareekhi alfaaz kahe jo har biwi aur dost ke liye misaal hain: 'Hargiz nahi! Allah ki qasam, Allah aap ko kabhi ruswa nahi karega! Aap rishtedari nibhate hain, be-bas logon ka bojh uthate hain, mohtajon ko kama kar dete hain, mehmaanon ki khatir-tawazo karte hain aur haq ke maamlon mein logon ki madad karte hain.'

Is ke baad Hazrat Khadijah Aap ﷺ ko apnay chacha-zad bhai 'Waraqah bin Naufal' ke paas le gayeen, jo zamana-e-jahiliyat mein Isaai ho gaye thay, Injeel ke aalim thay aur ab boorhe aur na-beena ho chukay thay. Jab Waraqah ne poora maajra suna toh unhone be-saakhta kaha: 'Yeh wahi Namoos (Jibreel) hain jo Allah Ta'ala ne Hazrat Musa (A.S) par nazil farmaye thay! Kaash main us waqt jawan aur zinda hota jab aap ki qaum aap ko shehar se nikaal degi!'

Nabi-e-Kareem ﷺ ne hairat se poochha: 'Kya log mujhe nikaal denge?' Waraqah ne jawab diya: 'Haan! Jab bhi koi insaan aisa haq paigham laaya hai, logon ne us se dushmani ki hai. Agar main us din tak zinda raha toh apni poori quwwat se aap ki madad karunga.' Kuch hi arsay baad Waraqah bin Naufal ka inteqaal ho gaya aur wahi ke nuzool mein mukhtasir waqfa (Fatrat-ul-Wahi) aaya, jis ke baad Surah Al-Muddathir ke saath risalat ki aalamgeer zimmedari ka aaghaz hua.""",
                contentEnglish = """When the Prophet confided his awe and fear, Khadijah reassured him with timeless conviction: 'Never! By Allah, He will never disgrace you. You uphold family ties, bear the burdens of the weak, assist the destitute, honor guests, and support truth.' She took him to her elderly Christian cousin Waraqah bin Nawfal, a scholar of scripture. Recognizing the revelation, Waraqah testified that this was the same noble angel (Gabriel) sent to Moses, predicting that Makkah would expel him and vowing to champion his cause if he lived to witness it.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "كَلَّا وَاللَّهِ مَا يُخْزِيكَ اللَّهُ أَبَدًا",
                        romanUrduTranslation = "Hargiz nahi! Allah ki qasam, Allah aap ko kabhi ruswa nahi karega.",
                        englishTranslation = "Never! By Allah, Allah will never disgrace you.",
                        reference = "Sahih al-Bukhari 3",
                        transliteration = "Kallaa wallaahi maa yukhzeekallaahu abadaa."
                    )
                ),
                reflectionUrdu = "Khush-kirdari aur logon ki bhalai insaan ke liye mushkil waqt mein sab se bada sahara hoti hai; saccha humsafar mushkil mein hausla ban kar saath khada rehta hai."
            ),
            BookPage(
                pageNumber = 3,
                titleUrdu = "Khufya Dawat Aur Sabiqun-al-Awwaloon",
                titleEnglish = "Three Years of Quiet Calling & First Believers",
                contentUrdu = """Wahi ke mukhtasir waqfay ke baad Surah Al-Muddathir ki ibtedai aayaat nazil huin: 'Aye chaadar odhne walay! Uthiye aur khabardaar kijiye, aur apnay Rab ki badai bayaan kijiye!' Is hukm ke baad Nabi-e-Kareem ﷺ ne ailaaniya mukhalifat se bachne aur buniyad mazboot karne ke liye teen saal tak khufya aur infiradi dawat ka aaghaz farmaya. Aap ﷺ sirf un mukhlis doston aur qareebi logon ke samnay haq pesh karte jin par bharosa tha.

Aurton mein sab se pehle Hazrat Khadijah (R.A), aazaad mardon mein Aap ﷺ ke bachpan ke dost Hazrat Abu Bakr As-Siddiq (R.A), bachon mein Hazrat Ali bin Abi Talib (R.A) aur aazaad-shuda ghulamon mein Hazrat Zaid bin Haritha (R.A) ne bina kisi hichkichahat ke Islam qabool kiya. Yeh chaar azeem hastiyan qasrat-e-eemaan aur jaan-nisaari ke pehle sitare thay.

Hazrat Abu Bakr Siddiq (R.A) ki barakat aur narm dawat ke zariye Makkah ke behtareen aur ba-asar naujawanon ne Islam qabool kiya—jin mein Hazrat Usman bin Affan, Hazrat Zubair bin Al-Awwam, Hazrat Abdur Rahman bin Awf, Hazrat Sa'd bin Abi Waqqas aur Hazrat Talha bin Ubaidullah (Razi Allahu Anhum) shamil thay. Ahle imaan apni namazein Makkah ki pahadi ghaatiyon mein chhup kar ada karte thay taakay Quraish ke shar se bacha ja sake aur Quran-e-Majeed ki roshni dilon mein gehri utar sake.""",
                contentEnglish = """After a brief pause in revelation, Surah al-Muddathir commanded: 'O you wrapped in garments, arise and warn!' The Prophet spent the first three years quietly inviting trusted relatives and close friends. The vanguard of believers were Khadijah among women, Abu Bakr among free men, Ali among youth, and Zayd bin Harithah among freedmen. Through Abu Bakr's sincere outreach, future pillars including Uthman, Zubayr, Abdur-Rahman bin Awf, Sa'd, and Talhah embraced Islam, praying discreetly in Makkah's secluded valleys while faith deepened within their hearts.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "يَا أَيُّهَا الْمُدَّثِّرُ ۝ قُمْ فَأَنذِرْ ۝ وَرَبَّكَ فَكَبِّرْ",
                        romanUrduTranslation = "Aye chaadar lapaitnay walay! Uthiye aur (logon ko) aagah kijiye, aur apnay Rab ki bazurgi bayaan kijiye!",
                        englishTranslation = "O you who covers himself, arise and warn! And your Lord glorify!",
                        reference = "Surah Al-Muddathir 74:1-3",
                        transliteration = "Yaa ayyuhal muddassir, qum fa-anzir, wa Rabbaka fakabbir."
                    )
                ),
                reflectionUrdu = "Kisi bhi azeem aur paayedaaar kaam ki kamyabi jald-baazi mein nahi, balkay khuloos, hikmat aur mazboot buniyad ki khamosh tarbiyat mein posheeda hoti hai."
            )
        )
    )

    val chapter6 = SeerahChapter(
        id = 6,
        part = BookPart.MAKKI_DAUR,
        titleUrdu = "Ailaan-e-Nubuwwat Aur Quraish Ke Mazalim",
        titleEnglish = "Open Preaching & Persecution in Makkah",
        era = "Makki Daur",
        hijriPeriod = "4–5 Nabawi",
        summaryUrdu = "Koh-e-Safa par khula ailaan-e-tauheed, Abu Lahab ki bad-kalami, Hazrat Bilal, Khabbab aur Aale Yasir R.A ki la-zawaal qurbaniyan aur Dar-e-Arqam ki tarbiyat.",
        pages = listOf(
            BookPage(
                pageNumber = 1,
                titleUrdu = "Koh-e-Safa Par Ailaan-e-Haq",
                titleEnglish = "Proclaiming the Truth on Mount Safa",
                contentUrdu = """Teen saal ki khufya dawat ke baad Allah Ta'ala ka hukm nazil hua: 'Aur apnay qareebi rishtedaron ko aagah kijiye!' Is par Nabi-e-Kareem ﷺ ne pehle Banu Hashim ko khane par bulaya aur tauheed ki dawat di, aur phir aik subah Koh-e-Safa ki choti par tashreef le gaye aur ahle Arab ke dastoor ke mutabiq buland awaaz se pukaara: 'Ya Sabahah!' (Subah ka khatra hai, jama ho jao!).

Tamam Quraish aur unke sardaar fauran Koh-e-Safa ke neeche jama ho gaye. Aap ﷺ ne sab se pehle unke zameer ko jhanjhora aur poochha: 'Agar main tumhein bataun ke is pahaadi ke peeche ghor-sawar tum par hamla karne ko tayyar khaday hain, toh kya tum meri baat sach mano ge?' Sab ne aik awaaz mein kaha: 'Haan! Humne aap ki zabaan se sirf sach hi suna hai!' Tab Aap ﷺ ne farmaya: 'Toh sun lo! Main tumhein ek shaded azaab ke aane se pehle khabardaar karne wala hoon; sirf aik Allah ki ibadat karo aur buton ki pooja chhorr do!'

Is haq pukaar ko sunte hi Aap ﷺ ka chacha Abu Lahab gussay mein cheekh utha: 'Tere liye saara din tabahi ho! Kya tune humein is baat ke liye jama kiya tha?' Is gustakhi par Allah Ta'ala ne Surah Al-Masad nazil farmai jis mein Abu Lahab aur uski bad-kirdar biwi ke ibrat-naak anjam ka ailaan kiya gaya. Yahin se Makkah mein haq aur baatil ka khula maarka shuru hua.""",
                contentEnglish = """After three years of private calling, Allah commanded open proclamation to close kin. Ascending Mount Safa, the Prophet ﷺ called the tribes of Quraysh. He asked, 'If I told you cavalry stood behind this valley ready to raid you, would you believe me?' They replied unanimously, 'Yes! We have heard only truth from you.' He warned them of impending reckoning and summoned them to Tawheed. Furious, his uncle Abu Lahab shouted curses—prompting the revelation of Surah al-Masad and marking the start of open confrontation.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "فَاصْدَعْ بِمَا تُؤْمَرُ وَأَعْرِضْ عَنِ الْمُشْرِكِينَ",
                        romanUrduTranslation = "Pas jis baat ka aap ko hukm diya gaya hai usay khul kar bayaan kar dijiye aur mushrikon se munh phair lijiye.",
                        englishTranslation = "So declare openly what you are commanded and turn away from the polytheists.",
                        reference = "Surah Al-Hijr 15:94",
                        transliteration = "Fasda' bimaa tu'maru wa a'rid 'anil mushrikeen."
                    )
                ),
                reflectionUrdu = "Haq bayaan karne walay ke liye sab se pehli taaqat uski apni sacchai aur saaf kirdar hoti hai, jis se dushman bhi inkaar nahi kar sakta."
            ),
            BookPage(
                pageNumber = 2,
                titleUrdu = "Sahaba-e-Kiram Par Zulm-o-Sitam",
                titleEnglish = "Steadfastness of the Oppressed Pioneers",
                contentUrdu = """Jab Quraish ke sardaaron ne dekha ke Islam ki roshni ruknay wali nahi, toh unhone musalmano ko sakht tareen aziyatein dena shuru kar diya. Khusoosan un ghulamon aur kamzor afraad ko nishana banaya gaya jin ka koi qabeela himayat karne wala na tha. Yeh sab kuch is liye kiya gaya taakay woh la-ilaha illallah se phir jayein, magar sahaba-e-kiram ne imaan ki hifazat mein apni jaanein nichawar kar deen.

Hazrat Bilal Habshi (R.A) ko unka zaalim maalik Umayyah bin Khalaf dopahar ki tapti ret par lita kar seenay par bhari pathar rakh deta aur gale mein rassi daal kar bachon ke haathon Makkah ki galiyon mein ghaseetwata. Magar Bilal (R.A) ki zabaan se sirf aik hi sada nikalti: 'Ahad! Ahad!' (Allah ek hai! Allah ek hai!). Aakhirkar Hazrat Abu Bakr (R.A) ne bhaari qeemat de kar unhein aazaad karwaya. Hazrat Khabbab bin Al-Aratt (R.A) ko sulaghte koilon par litaya gaya yahan tak ke unki kamar ki charbi pighal kar aag bujha deti.

Hazrat Yasir, unki zauja Hazrat Sumayyah aur betay Hazrat Ammar (Razi Allahu Anhum) par aise mazalim tode gaye jin se pathar dil bhi kaanp uthein. Abu Jahl ne bay-rehami se Hazrat Sumayyah (R.A) ko neza maar kar shaheed kiya; woh Islam ki pehli shaheed khatoon theen. Rasoolullah ﷺ jab is khandan ke paas se guzarte toh bheegi aankhon se tasalli dete: 'Sabr karo aye Aale Yasir! Tumhara waada Jannat ka hai!'""",
                contentEnglish = """Failing to silence the message, Quraysh unleashed savage torture against defenseless believers. Bilal al-Habashi was pinned beneath heavy boulders on scorching sand yet gasped only 'Ahad! Ahad!' (One God!) until Abu Bakr bought his freedom. Khabbab bin al-Aratt was pressed onto glowing embers. The family of Yasir endured unbearable agony; Abu Jahl speared Sumayyah to death, making her Islam's first martyr. Passing by in anguish, the Prophet comforted them: 'Be patient, O family of Yasir! Your appointed home is Paradise.'""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "صَبْرًا يَا آلَ يَاسِرٍ فَإِنَّ مَوْعِدَكُمُ الْجَنَّةُ",
                        romanUrduTranslation = "Sabr karo aye Aale Yasir! Beshak tumhara thikana Jannat hai.",
                        englishTranslation = "Be patient, O family of Yasir! Indeed your promised destination is Paradise.",
                        reference = "Al-Mustadrak al-Hakim 3/383",
                        transliteration = "Sabran yaa Aala Yaasir, fa-inna maw'idakumul Jannah."
                    )
                ),
                reflectionUrdu = "Aaj hum tak deen-e-haq ki jo daulat pohanchi hai, woh pehle musalmano ke sabr, khoon aur la-zawaal qurbaniyon ki amaanat hai."
            ),
            BookPage(
                pageNumber = 3,
                titleUrdu = "Dar-e-Arqam: Tarbiyat-Gah-e-Islam",
                titleEnglish = "Dar al-Arqam: Sanctuary of Spiritual Training",
                contentUrdu = """Mazalim ke is sakht tareen mahol mein Nabi-e-Kareem ﷺ ne Koh-e-Safa ke daaman mein waqay ek naujawan sahabi 'Hazrat Arqam bin Abi Arqam' (R.A) ke ghar ko apna khufya markaz banaya. Yeh ghar Quraish ki nazar se door aur mehfooz tha, aur yahin baith kar Rasoolullah ﷺ musalmano ko ikattha farmate, un par nazil shuda Quran ki aayaat parh kar sunate, unke dilon ka tazkiya farmate aur namaz o zikr sikhate.

Dar-e-Arqam ki yeh khoobsurat dars-gah qareeb teen chaar saal tak Islam ka markazi madrasa rahi. Naye musalman honay walay har shakhs ko wahin le jaya jata, jahan Nabi-e-Rehmat ﷺ ki sohbat, mohabbat aur Quran ki shifa unke andar aisa imaan aur himmat bhar deti ke woh duniya ki kisi bhi taqat se nahi dartay thay. Hazrat Umar bin Al-Khattab (R.A) samait kayi azeem sahaba ne yahin haath par haath rakh kar Islam qabool kiya.

Dar-e-Arqam humein yeh zaroori dars deta hai ke daawat aur inqilab sirf naaron aur ehtijaaj se nahi aata. Pehle dilon ki tarbiyat, ilm ki pukhtagi, akhlaq ki safai aur aapas ka mazboot ittehad zaroori hota hai. Is aaghosh mein jin logon ne tarbiyat paai, wahi baad mein dunya ke sab se aadil hukmaran, muallim aur rehnuma banay.""",
                contentEnglish = """Amidst intensifying persecution, the Prophet ﷺ discreetly established the house of young companion Arqam bin Abi al-Arqam near Mount Safa as Islam's training center. For several formative years, believers gathered safely within Dar al-Arqam to memorize fresh revelation, purify their hearts, pray collectively, and absorb prophetic character. Many illustrious companions—culminating with Umar bin al-Khattab—embraced Islam inside its walls. It stood as enduring proof that lasting transformation begins with disciplined knowledge, sincere brotherhood, and inner spiritual refinement.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "هُوَ الَّذِي بَعَثَ فِي الْأُمِّيِّينَ رَسُولًا مِّنْهُمْ يَتْلُو عَلَيْهِمْ آيَاتِهِ وَيُزَكِّيهِمْ وَيُعَلِّمُهُمُ الْكِتَابَ وَالْحِكْمَةَ",
                        romanUrduTranslation = "Wahi (Allah) hai jisne ummiyon mein unhi mein se ek Rasool bheja jo un par Uski aayaat ki tilawat karta hai, unka tazkiya karta hai aur unhein Kitaab aur Hikmat sikhata hai.",
                        englishTranslation = "It is He who sent among the unlettered a Messenger reciting to them His verses, purifying them, and teaching them the Book and wisdom.",
                        reference = "Surah Al-Jumu'ah 62:2",
                        transliteration = "Huwallazee ba'asa fil ummiyyeena Rasoolam minhum yatloo 'alayhim aayaatihee wa yuzakkeehim wa yu'allimuhumul Kitaaba wal hikmah."
                    )
                ),
                reflectionUrdu = "Kamyabi ki asal kunji chup-chaap apni roohani tarbiyat, Quran se ta'alluq aur achay saathiyon ki sohbat ko mazboot banana hai."
            )
        )
    )

    val chapter7 = SeerahChapter(
        id = 7,
        part = BookPart.MAKKI_DAUR,
        titleUrdu = "Hijrat-e-Habsha Aur Hazrat Hamzah o Umar R.A Ka Islam",
        titleEnglish = "Migration to Abyssinia & Conversion of Hamzah & Umar",
        era = "Makki Daur",
        hijriPeriod = "5–6 Nabawi",
        summaryUrdu = "Habsha ki taraf do hijratein, Najjashi ke darbar mein Hazrat Ja'far R.A ka azeem khitab, aur Hazrat Hamzah aur Hazrat Umar Farooq R.A ke Islam se musalmano ki quwwat.",
        pages = listOf(
            BookPage(
                pageNumber = 1,
                titleUrdu = "Hijrat-e-Habsha Aur Najjashi Ka Darbar",
                titleEnglish = "Sanctuary in Abyssinia & Address Before the Negus",
                contentUrdu = """Jab Makkah mein musalmano par jeena tang kar diya gaya toh nabuwwat ke paanchwein (5th) saal Rasoolullah ﷺ ne farmaya: 'Tum log Habsha (Ethiopia) ki zameen ki taraf nikal jao; wahan ka badshah ek aadil insaan hai, uski hukoomat mein kisi par zulm nahi hota.' Is ijazat par pehle qaaflay mein barah (12) mard aur chaar (4) aurtein khufya taur par samandar paar kar ke Habsha pohanchay; un mein Hazrat Usman bin Affan aur unki zauja Hazrat Ruqayyah (bint-e-Rasool ﷺ) shamil thay. Baad mein doosri badi hijrat mein tirasi (83) mard aur athara (18) khawateen wahan pohanchein.

Quraish ne musalmano ka sukoon bardaasht na kiya aur Amr bin Al-Aas aur Abdullah bin Abi Rabi'ah ko qeemti tohfon ke saath badshah Najjashi ke paas bheja taakay musalmano ko wapas Makkah le aayein. Najjashi ne dono taraf ki baat sunne ka insaaf-pasand faisla kiya aur musalmano ko darbar mein bulaya. Musalmano ke tarjumaan Hazrat Ja'far bin Abi Talib (R.A) ne aisi pur-asar aur sachi taqreer ki jisne darbar ke dilon ko hila diya.

Unhone farmaya: 'Aye badshah! Hum jahiliyat mein doobay hue thay, buton ko poojtay, murdaar khaatay, bad-kaari karte aur kamzor ko sataatay thay. Phir Allah ne hum mein ek Rasool bheja jis ki sachaai, amaanat aur paak-daamani hum bachpan se jaantay thay; unhone humein sirf aik Allah ki ibadat, sachai, amaanat-daari aur rehm ka hukm diya.' Phir unhone Surah Maryam ki ibtedai aayaat sunaeen. Najjashi ki aankhon se aansoo beh paray aur usne Quraish ke tohfe lauta kar farmaya: 'Yeh kalaam aur Isa (A.S) ka laaya hua noor aik hi chashmay se niklay hain!'""",
                contentEnglish = """When persecution peaked in the fifth year of Prophethood, the Prophet advised vulnerable believers to migrate to Abyssinia under its just Christian king, the Negus. Two waves crossed the Red Sea—first 16 believers including Uthman and Ruqayyah, then over 100. Quraysh dispatched envoys bearing lavish gifts demanding their extradition. Speaking for the refugees, Ja'far bin Abi Talib eloquently contrasted pagan darkness with Islam's justice and recited Surah Maryam. Tears streaming down his beard, the Negus declared these words emanated from the same divine lamp as Jesus's gospel and granted lasting sanctuary.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "إِنَّ هَٰذَا وَالَّذِي جَاءَ بِهِ مُوسَىٰ لَيَخْرُجُ مِنْ مِشْكَاةٍ وَاحِدَةٍ",
                        romanUrduTranslation = "Beshak yeh kalaam aur jo kuch Musa (aur Isa A.S) laaye, dono ek hi chiraagh-daan (noor ke sarchashmay) se nikaltay hain.",
                        englishTranslation = "Indeed this and what Moses brought shine forth from the very same lamp.",
                        reference = "Seerat Ibn Hisham 1/336 (Musnad Ahmad 1740)",
                        transliteration = "Inna haazaa wallazee jaa'a bihee Moosaa la-yakhruju min mishkaatin waahidah."
                    )
                ),
                reflectionUrdu = "Insaaf aur sachai kisi bhi mazhab ya khittay ke dilon ko fatah kar leti hai; deen ke difaa mein daleel, adab aur Quran ki khoobsurat tilawat sab se bada asar rakhti hai."
            ),
            BookPage(
                pageNumber = 2,
                titleUrdu = "Hazrat Hamzah (R.A) Ka Dakhla-e-Islam",
                titleEnglish = "Hamzah: The Lion of Allah Embraces Islam",
                contentUrdu = """Nabuwwat ke chatay (6th) saal ek aisa waqia pesh aaya jisne Makkah ke haalat mein ek nayi quwwat bhar di. Ek din Abu Jahl ne Safa ke paas Rasoolullah ﷺ ko tanha paa kar nihayat ghatiya gaaliyan deen aur bad-tameezi ki, magar Nabi-e-Rehmat ﷺ sabr ke saath khamosh guzar gaye. Yeh saara manzar Abdullah bin Jud'an ki ek kaneez dekh rahi thi.

Thori der baad Rasoolullah ﷺ ke chacha aur Arab ke sab se bahadur shikaari 'Hazrat Hamzah bin Abdul Muttalib' shikaar se wapas aaye. Us kaneez ne unhein saari baat batai. Hazrat Hamzah ka khoon khaul utha; woh seedha Khana-e-Kaba ke sahn mein pohanche jahan Abu Jahl apnay saathiyon mein baitha tha. Unhone apni mazboot kamaan se uske sar par aisa waar kiya jis se khoon beh nikla aur garaj kar farmaya: 'Tu Muhammad ko gaali deta hai halankay main bhi uske deen par hoon aur jo woh kehta hai wahi kehta hoon! Agar himmat hai toh mujh se muqabla kar!'

Pehle Hazrat Hamzah ne qabailee ghairat mein yeh ailaan kiya tha, magar jab ghar aa kar unhone ghaur kiya toh Allah Ta'ala ne unke seenay ko Islam ke liye khol diya. Agli subah woh khud Rasoolullah ﷺ ki khidmat mein haazir hue aur sachay dil se kalma parh liya. Hazrat Hamzah ke Islam se musalmano ko bahut hausla mila aur Quraish ko ehsaas hua ke ab Muhammad ﷺ ki hifazat ke liye shair-dil bahadur kharay hain.""",
                contentEnglish = """In the sixth year of Prophethood, Abu Jahl viciously insulted the Prophet near Safa; the Prophet endured silently with dignity. Witnessing the abuse, a servant girl informed Hamzah bin Abdul-Muttalib upon his return from hunting. Furious, the famed warrior marched straight to the Ka'bah, struck Abu Jahl's head with his bow until it bled, and roared: 'Do you insult him while I follow his religion? Strike me back if you dare!' That night, reflection turned tribal loyalty into deep conviction, and Hamzah stood henceforth as 'the Lion of Allah.'""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "سَيِّدُ الشُّهَدَاءِ حَمْزَةُ بْنُ عَبْدِ الْمُطَّلِبِ",
                        romanUrduTranslation = "Shaheedon ke sardaar Hazrat Hamzah bin Abdul Muttalib (R.A) hain.",
                        englishTranslation = "The master of martyrs is Hamzah bin Abdul-Muttalib.",
                        reference = "Al-Mustadrak al-Hakim 3/215",
                        transliteration = "Sayyidush-shuhadaa'i Hamzatu bnu 'Abdil Muttalib."
                    )
                ),
                reflectionUrdu = "Allah Ta'ala kabhi kisi banday ke ek chhotay se sacchay qadam ko daimi hidayat aur azeem darjay ka zariya bana deta hai."
            ),
            BookPage(
                pageNumber = 3,
                titleUrdu = "Hazrat Umar Farooq (R.A) Ka Islam Aur Quwwat",
                titleEnglish = "Umar bin al-Khattab Transforms History",
                contentUrdu = """Hazrat Hamzah (R.A) ke Islam laane ke sirf teen din baad Makkah mein Islam ki doosri sab se badi fatah hui. Nabi-e-Kareem ﷺ ne raat ko haath utha kar dua farmai thi: 'Aye Allah! Umar bin Al-Khattab ya Abu Jahl bin Hisham mein se jo tujhe zyada pasand ho, uske zariye Islam ko izzat ataa farma!' Aur Allah ki qudrat ne Umar bin Al-Khattab (R.A) ko is azeem izzat ke liye muntakhib kiya.

Umar us waqt sakht mizaj aur Islam ke shiddat se mukhalif thay. Ek din woh nangi talwar le kar Rasoolullah ﷺ ko qatl karne ke iraday se niklay. Raastay mein Nu'aym bin Abdullah ne unhein bataya ke pehle apnay ghar ki khabar lo—tumhari behen Fatimah aur behnoi Saeed bin Zaid bhi musalman ho chukay hain! Umar gussay mein behen ke ghar pohanche; andar se Quran ki tilawat ki awaaz aa rahi thi. Gussay mein unhone dono ko zakhmi kar diya, magar unki behen ne bahaduri se kaha: 'Umar! Jo chaaho kar lo, hum Islam chhorr nahi saktay!'

Behen ke chehray par khoon dekh kar Umar ka sakht dil pighal gaya. Paak ho kar jab unhone Surah Ta-Ha ki aayaat parhein—'Beshak Main hi Allah hoon, Mere siwa koi mabood nahi, pas Meri ibadat karo!'—toh aankhein nam ho gayeen aur woh seedha Dar-e-Arqam pohanch kar Rasoolullah ﷺ ke haath par musalman ho gaye. Us din pehli baar musalmano ne khul kar Khana-e-Kaba mein ja kar ba-jamaat namaz ada ki, aur Hazrat Umar ko 'Al-Farooq' (haq aur baatil mein farq karne walay) ka laqab mila.""",
                contentEnglish = """Three days after Hamzah's conversion, the Prophet's heartfelt prayer—'O Allah, honor Islam with whichever of Abu Jahl or Umar is dearer to You'—was answered. Striding out sword in hand to kill the Prophet, Umar learned his sister Fatimah and brother-in-law Sa'id had embraced Islam. Finding them reading scripture, he struck them until Fatimah bled yet stood resolute. Remorseful, Umar cleansed himself and read Surah Ta-Ha: 'Indeed, I am Allah! There is no deity except Me.' Deeply humbled, he hurried to Dar al-Arqam to embrace Islam—enabling Muslims to march to the Ka'bah and pray openly for the first time.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "إِنَّنِي أَنَا اللَّهُ لَا إِلَٰهَ إِلَّا أَنَا فَاعْبُدْنِي وَأَقِمِ الصَّلَاةَ لِذِكْرِي",
                        romanUrduTranslation = "Beshak Main hi Allah hoon, Mere siwa koi mabood nahi; pas Meri ibadat karo aur Meri yaad ke liye namaz qayam karo.",
                        englishTranslation = "Indeed, I am Allah. There is no deity except Me, so worship Me and establish prayer for My remembrance.",
                        reference = "Surah Ta-Ha 20:14",
                        transliteration = "Innanee anallaahu laa ilaaha illaa anaa fa'budnee wa aqimis-salaata li-zikree."
                    )
                ),
                reflectionUrdu = "Quran-e-Majeed ka kalaam pathar se pathar dil ko bhi mom kar ke hidayat se bhar deta hai, aur Allah ki dua kabhi radd nahi hoti."
            )
        )
    )
}
