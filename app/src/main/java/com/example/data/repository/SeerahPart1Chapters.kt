package com.example.data.repository

import com.example.data.model.ArabicQuote
import com.example.data.model.BookPage
import com.example.data.model.BookPart
import com.example.data.model.SeerahChapter

object SeerahPart1Chapters {

    val chapter1 = SeerahChapter(
        id = 1,
        part = BookPart.PRE_ISLAM,
        titleUrdu = "Jazeerat-ul-Arab, Qabail Aur Jahiliyat Ka Daur",
        titleEnglish = "Location, Arab Tribes & Pre-Islamic Era",
        era = "Qabl-az-Nabuwwat",
        hijriPeriod = "Qadeem Tareekh",
        summaryUrdu = "Jazeerat-ul-Arab ki geographi ahmiyat, Arab ke teen qadeem giroh, Deen-e-Ibrahimi se but-parasti ka safar aur Jahiliyat ke muashrati o akhlaqi haalaat.",
        pages = listOf(
            BookPage(
                pageNumber = 1,
                titleUrdu = "Jazeerat-ul-Arab Aur Qadeem Arab Qabail",
                titleEnglish = "Geography & Three Groups of Arab Tribes",
                contentUrdu = """Lafzi aitbaar se 'Arab' ke maani sehra, bayabaan aur aisi be-aab-o-giyah zameen ke hain jahan paani aur sabza bahut kam paya jata ho. Tareekh ke aaghaz se hi yeh khitta aur iske bashinday isi naam se pehchanay gaye hain. Geographi lihaz se Jazeerat-ul-Arab dunya ke teen bade barr-e-aazmon—Asia, Africa aur Europe—ke sangam par waqay hai. Iske maghrib mein Behra-e-Ahmar (Red Sea), mashriq mein Khaleej-e-Fars (Arabian Gulf), junoob mein Behra-e-Arab aur shumaal mein Shaam aur Iraq ke zarkhez maidaan hain.

Is ahem tijarati aur tahzeebi murakkab ki wajah se Jazeerat-ul-Arab hamesha se qafilay aur tajiron ka markaz raha. Tareekh-daanon ne Arab aqwaam ko nasal aur tareekhi pesh-manzar ke aitbaar se teen buniyadi hisson mein taqseem kiya hai. Pehla giroh 'Arab-e-Baa'ida' (fana hone walay Arab) kehlata hai, jin ki mukammal tafseelaat tareekh mein mehfooz na reh sakeen; un mein Qaum-e-Aad, Samood, Tasam, Jadis aur Imlaaq shamil hain. Doosra giroh 'Arab-e-Aariba' (khalis Arab) hai, jo Qahtan ki aulaad hain aur asal mein Yemen ke khittay mein aabaad thay, jin se Himyar aur Kahlan ke mashhoor qabail phailay.

Teesra giroh 'Arab-e-Musta'riba' (Arab ban janay walay) kehlata hai, aur yeh Sayyidna Ismail (Alaihis Salam) ki aal o aulaad se hain jinhein Adnani Arab bhi kaha jata hai. Hazrat Ibrahim (Alaihis Salam) ne Allah Ta'ala ke hukm se apni zauja Hazrat Hajra aur sheerdkhwaar farzand Hazrat Ismail (Alaihis Salam) ko Makkah ki khushk aur ghair-aabaad wadi mein laa basaya. Wahan qudrat ke karishmay se Aab-e-Zamzam ka mubarak chashma jaari hua aur Qabeela-e-Jurhum aabaad hone laga, jahan se aage chal kar Quraish aur Nabi-e-Kareem ﷺ ka mubarak khandan zahoor-pazeer hua.""",
                contentEnglish = """Linguistically, 'Arab' signifies deserts and barren lands. Geographically positioned at the crossroads of Asia, Africa, and Europe, the Arabian Peninsula is bordered by the Red Sea, Persian Gulf, Arabian Sea, and the fertile lands of Syria and Iraq. Historians divide Arabs into three lineages: the Perishing Arabs ('Ad and Thamud), the Pure Arabs (Qahtanian tribes from Yemen), and the Arabized Arabs (descendants of Prophet Ismail through Adnan). By divine command, Prophet Ibrahim settled Hagar and infant Ismail in the barren valley of Makkah, where the Zamzam spring miraculously gushed forth.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "رَّبَّنَا إِنِّي أَسْكَنتُ مِن ذُرِّيَّتِي بِوَادٍ غَيْرِ ذِي زَرْعٍ عِندَ بَيْتِكَ الْمُحَرَّمِ",
                        romanUrduTranslation = "Aye hamare Rab! Beshak maine apni aulaad mein se kuch ko tere ba-hurmat ghar ke paas ek be-kheti wadi mein laa basaya hai.",
                        englishTranslation = "O our Lord! I have settled some of my descendants in an uncultivated valley near Your Sacred House.",
                        reference = "Surah Ibrahim 14:37",
                        transliteration = "Rabbanaa innee askantu min zurriyyatee bi-waadin ghayri zee zar'in 'inda Baytikal Muharram."
                    )
                ),
                reflectionUrdu = "Allah Ta'ala par kaamil tawakkul aur bharosa har be-saro-saamani ko daimi barkat aur aabadi mein badal deta hai, jaisa ke Hazrat Hajra aur Hazrat Ismail (A.S) ke liye Zamzam jaari hua."
            ),
            BookPage(
                pageNumber = 2,
                titleUrdu = "Deen-e-Ibrahimi Se But-Parasti Tak",
                titleEnglish = "From Pure Monotheism to Idolatry",
                contentUrdu = """Ibtida mein ahle Arab aur khaas kar Makkah ke bashinday Hazrat Ibrahim aur Hazrat Ismail (Alaihimus Salam) ki paakiza tawheed par qayam thay. Woh sirf Allah Wahda-hu La Sharika Lahu ki ibadat karte, Baitullah ka hajj baja laate aur shirk se nafrat karte thay. Magar sadiyan guzarne ke sath sath qaum ki aqli o roohani haalat badalti gayi aur woh asal deeni taleemat se door hone lagay.

Is gumrahi ki buniyad Qabeela Khuza'a ke ek mashhoor sardaar 'Amr bin Luhai' ne rakhi. Apni qaum mein woh ek sakhi, deendaar aur qabil-e-ihtiram shakhs mana jata tha. Ek martaba woh tijarat ke silsilay mein Shaam ke safar par gaya aur wahan usne logon ko buton ki pooja karte dekha. Chunkay Shaam ambiya-e-kiram aur aasmaani kitabon ka markaz raha tha, Amr bin Luhai ne yeh dhoka khaya ke yeh ibadat ka koi behtar tareeqa hai. Woh wahan se 'Hubal' naam ka ek bada but khareed kar Makkah laaya aur usay Khana-e-Kaba ke andar nasab kar ke logon ko uski pooja ki dawat di.

Uske baad shirk ki aag poore Hijaz aur Jazeerat-ul-Arab mein phail gayi. Qadid mein 'Manaat', Taif mein 'Laat' aur Nakhlah mein 'Uzza' ko bade maboodon ka darja de diya gaya. Har ghar aur qabeelay ka apna alag but ban gaya, yahan tak ke jab log safar par nikalte aur koi but saath na hota toh chaar khoobsurat pathar chunte, sab se acche pathar ko apna mabood bana lete aur baqi teen par handiya rakh kar khana pakate. Fath-e-Makkah ke din Khana-e-Kaba ke ird-gird teen so saath (360) but maujood thay, jinhein Nabi-e-Rehmat ﷺ ne apni kamaan se gira kar haq ko buland farma diya.""",
                contentEnglish = """Originally, the Arabs upheld the pure monotheism of Ibrahim and Ismail. Over generations, religious clarity faded. 'Amr bin Luhai, a respected chieftain of Khuza'a, introduced idolatry after seeing people worship idols in Syria. He brought back Hubal and placed it inside the Ka'bah. Soon Manat, Al-Lat, and Al-'Uzza became dominant idols across Arabia. Paganism became so pervasive that by the Conquest of Makkah, 360 idols surrounded the Sacred House until the Prophet ﷺ dismantled them all.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "وَقُلْ جَاءَ الْحَقُّ وَزَهَقَ الْبَاطِلُ ۚ إِنَّ الْبَاطِلَ كَانَ زَهُوقًا",
                        romanUrduTranslation = "Aur farma dijiye ke haq aa gaya aur baatil mit gaya; beshak baatil toh mitne hi ke liye hai.",
                        englishTranslation = "And say: Truth has come, and falsehood has vanished. Surely falsehood is ever bound to vanish.",
                        reference = "Surah Al-Isra 17:81",
                        transliteration = "Wa qul jaa'al haqqu wa zahaqal baatilu, innal baatila kaana zahooqaa."
                    )
                ),
                reflectionUrdu = "Biddat aur rasm-e-jahiliyat shuru mein choti aur khush-numa lagti hai, magar agar usay waqt par na roka jaye toh woh poori qaum ke aqeeday ko bigaad kar rakh deti hai."
            ),
            BookPage(
                pageNumber = 3,
                titleUrdu = "Arab Muashra, Siyasat Aur Akhlaqi Haalaat",
                titleEnglish = "Pre-Islamic Society, Politics & Moral Decay",
                contentUrdu = """Islam ki aamad se pehle Arab siyasi taur par bikhray hue thay aur kisi ek markazi hukoomat ke tehat nahi thay. Unke shumaal mein Roomi (Byzantine) aur mashriq mein Faarsi (Sasanian) jaisi do azeem saltanatein thi, jo aik doosre se barabar jang karti rehti theen. Jazeerat-ul-Arab ke andar qabailee nizam raaij tha, jahan har qabeelay ka sardaar apni qaum ka haakim hota tha. Chhoti chhoti baaton—maslan ghoray ki daud ya paani ke chashmay—par naslon tak chalne wali khoon-rez jangein chhid jaati theen, jaise Harb-e-Basoos jo chaalis saal tak jaari rahi.

Muashrati taur par aurat ka martaba nihayat kamzor tha. Zayda-tar qabail mein beti ki paidaish ko aar aur zillat samjha jata tha, aur kai bad-naseeb baap apni masoom bachiyon ko zinda dargor (zinda dafan) kar dete thay. Sharaab-noshi, juaa-baazi, sood-khori aur qabailee asabiyat aam waba ban chuki thi. Ghulaamon aur kamzor logon ke koi buniyadi huqooq na thay; taqatwar apna hukm kamzor par laad deta tha.

Taham is andhere daur mein bhi ahle Arab ke andar kuch qabil-e-qadr ausaaf baqi thay, jin ki Allah ke Rasool ﷺ ne baad mein islahaat ke saath qadar farmai. Un mein mehmaan-nawaazi, waaday ki pabandi, jurrat-o-shuja'at, gairat-mandi aur fasaahat-o-balaghat (shaandaar zabaan o shairi) shaamil thay. Isi wajeh se jab aasmaani wahi utri toh usne is behtareen maadi o zabaani johar ko nikhara aur aik aisi azeem ummat tayyar ki jisne dunya ko ilm, adl aur rehmat ka naya raasta dikhaya.""",
                contentEnglish = """Before Islam, Arabia was politically fragmented into feuding tribes squeezed between the warring Byzantine and Persian empires. Tribal pride ignited decades-long blood feuds such as the forty-year War of Basus. Socially, women were oppressed and female infanticide occurred among certain clans, while drinking, gambling, and usury ravaged society. Yet noble traits survived—legendary hospitality, fidelity to promises, courage, honor, and extraordinary eloquence in Arabic poetry—qualities Islam later refined and elevated for the benefit of mankind.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "وَإِذَا الْمَوْءُودَةُ سُئِلَتْ ۝ بِأَيِّ ذَنبٍ قُتِلَتْ",
                        romanUrduTranslation = "Aur jab zinda gaadi hui bachi se poochha jayega ke woh kis gunah ki wajah se qatl ki gayi?",
                        englishTranslation = "And when the girl buried alive is asked: For what sin was she killed?",
                        reference = "Surah At-Takwir 81:8-9",
                        transliteration = "Wa izal maw'oodatu su'ilat, bi-ayyi zambin qutilat."
                    )
                ),
                reflectionUrdu = "Kisi bhi muashray ki taraqqi aur tabahi ka asli mayaar uske akhlaq, insaaf aur kamzor tabqon—khusoosan auraton aur bachon—ke huqooq ke ehtiraam se pehchana jata hai."
            )
        )
    )

    val chapter2 = SeerahChapter(
        id = 2,
        part = BookPart.PRE_ISLAM,
        titleUrdu = "Nasab-e-Mubarak, Zamzam Aur Ashab-ul-Feel",
        titleEnglish = "Noble Lineage, Zamzam & Year of the Elephant",
        era = "Qabl-az-Nabuwwat",
        hijriPeriod = "Qabl-az-Wiladat",
        summaryUrdu = "Quraish aur Banu Hashim ka paakiza nasab, Hazrat Abdul Muttalib ke haathon Zamzam ki dobara khudai, aur Abrahah ke haathi walay lashkar ki tabahi.",
        pages = listOf(
            BookPage(
                pageNumber = 1,
                titleUrdu = "Khandan-e-Nabwi ﷺ: Qusayy Aur Hashim",
                titleEnglish = "The Sacred Lineage: Qusayy & Hashim",
                contentUrdu = """Sayyid-ul-Mursaleen Hazrat Muhammad Mustafa ﷺ ka nasab-e-mubarak tamam qabail-e-Arab mein sab se aala, shareef aur paakiza tha. Aap ﷺ ke dada par-dadaon ka silsila Adnan tak bil-ittefaq pohanchta hai, aur Adnan Hazrat Ismail bin Ibrahim (Alaihimus Salam) ki aulad mein se thay. Quran aur sahih ahadees gawaahi deti hain ke Allah Ta'ala ne is aakhri Paighambar ke liye dunya ka sab se behtareen qabeela (Quraish) aur us mein sab se behtareen khandan (Banu Hashim) chuna.

Aap ﷺ ke chouthay dada 'Qusayy bin Kilab' thay, jinhone bikhray hue Quraish ko dobara Makkah mein muttahid kiya aur Khana-e-Kaba ke tamaam ahem ohday—maslan Siqayah (haajiyon ko paani pilana), Rifadah (haajiyon ki mehmaan-nawaazi), Hijabah (Kaba ki chabi rakhna) aur Dar-un-Nadwah ki sarbarahi—ek nizam ke tehat qayam kiye. Qusayy ke baad unke potay 'Hashim' (jin ka asal naam Amr tha) ne is khidmat ko nayi oonchaiyon tak pohanchaya.

Hashim ko yeh laqab is liye mila ke unhone Makkah ke qahat mein haajiyon ke liye rotiyan choor kar ke sareed tayyar karwaya tha. Unhone garmi mein Shaam aur sardi mein Yemen ke tijarati safar (Ilaf) qayam kiye, jis ka zikr Quran-e-Majeed mein Surah Quraish mein aaya hai. Hashim ke farzand 'Abdul Muttalib' thay, jin ki sakhawat aur wajaahat ki wajah se ahle Makkah unhein 'Fayyaz' (behadd sakhi) keh kar pukarte thay.""",
                contentEnglish = """Prophet Muhammad ﷺ descended from the purest and noblest lineage among the Arabs—through Adnan to Prophet Ismail and Ibrahim. His fourth-generation ancestor Qusayy bin Kilab united the Quraysh inside Makkah and institutionalized key services of the Sacred House, including Dar-un-Nadwah and pilgrimage hospitality. Qusayy's grandson Hashim established the seasonal summer and winter trade caravans to Syria and Yemen mentioned in Surah Quraysh, and famously earned his name by crumbling bread into broth to feed pilgrims during famine.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "لِإِيلَافِ قُرَيْشٍ ۝ إِيلَافِهِمْ رِحْلَةَ الشِّتَاءِ وَالصَّيْفِ",
                        romanUrduTranslation = "Quraish ko maanoos karne ki wajah se, yaani unhein sardi aur garmi ke tijarati safaron se maanoos karne par (Allah ki ibadat karein).",
                        englishTranslation = "For the accustomed security of the Quraysh—their accustomed security in the caravan of winter and summer.",
                        reference = "Surah Quraysh 106:1-2",
                        transliteration = "Li-eelaafi Quraysh, eelaafihim rihlatash-shitaa'i was-sayf."
                    )
                ),
                reflectionUrdu = "Khidmat-e-khalq, mehmaan-nawaazi aur qabailee ittehad ne Banu Hashim ko pooray Arab mein ba-waqaar aur mehboob bana diya tha."
            ),
            BookPage(
                pageNumber = 2,
                titleUrdu = "Hazrat Abdul Muttalib Aur Aab-e-Zamzam Ki Bazyaft",
                titleEnglish = "Abdul-Muttalib & Rediscovery of Zamzam",
                contentUrdu = """Jab Qabeela-e-Jurhum Makkah se nikala gaya toh unhone Aab-e-Zamzam ke chashmay ko mitti se bhar kar ghayab kar diya tha. Sadiyon tak kisi ko maloom na tha ke Zamzam kahan hai. Phir Hazrat Abdul Muttalib ko lagataar teen raatein khwab mein hukm diya gaya ke woh Zamzam ka chashma khodein aur uski nishaniyan batai gayeen. Agli subah woh apnay eklautay betay Harith ke saath faawda le kar Khana-e-Kaba ke paas pohanchay aur khudai shuru ki.

Jab Zamzam ka paani ubal para toh Quraish ke deegar qabail ne is sharaf mein sharakat ka mutaliba kiya. Abdul Muttalib ne inkaar kiya aur kaha ke yeh hukm khaas mere liye tha. Baat barhi toh tay hua ke faislay ke liye Shaam ki janib ek kaahina ke paas jaya jaye. Raastay mein sehra ki garmi se Quraish ka paani khatam ho gaya aur maut saamne nazar aane lagi; tab Abdul Muttalib ki oontni ke paaon tale se meetha paani phoot para. Yeh nishani dekh kar Quraish sharaminda hue aur Zamzam ki khidmat Abdul Muttalib ke supurd kar di.

Is mauqay par sirf ek beta hone ki kami mehsoos kar ke Abdul Muttalib ne mannat maani thi ke agar Allah unhein das betay dega toh un mein se ek ko Allah ki raah mein qurban karenge. Jab das betay jawan hue toh qura unke sab se piyare betay 'Hazrat Abdullah' ke naam nikla. Quraish ke sardaaron ke mashwaray se das oonton ke bajaye so (100) oont qurban kar ke Abdullah ki jaan bachai gayi. Yehi Hazrat Abdullah Nabi-e-Kareem ﷺ ke waalid-e-mohtaram banay, aur unka nikah Hazrat Aminah bint Wahb se hua.""",
                contentEnglish = """Centuries after Jurhum buried the well of Zamzam, Abdul-Muttalib was repeatedly instructed in a dream to excavate it. Assisted by his only son Harith, he uncovered the ancient spring. When Quraysh clans disputed his right, a miraculous desert spring saved them from thirst en route to arbitration, prompting them to concede Zamzam's stewardship to him. Having vowed to sacrifice one son if blessed with ten, the lot fell on his beloved son Abdullah—who was ransomed for one hundred camels and later married Aminah bint Wahb, the mother of the Prophet ﷺ.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "إِنَّ اللَّهَ اصْطَفَى كِنَانَةَ مِنْ وَلَدِ إِسْمَاعِيلَ، وَاصْطَفَى قُرَيْشًا مِنْ كِنَانَةَ، وَاصْطَفَى مِنْ قُرَيْشٍ بَنِي هَاشِمٍ، وَاصْطَفَانِي مِنْ بَنِي هَاشِمٍ",
                        romanUrduTranslation = "Beshak Allah ne aulad-e-Ismail mein se Kinanah ko chuna, Kinanah mein se Quraish ko chuna, Quraish mein se Banu Hashim ko chuna aur Banu Hashim mein se mujhe chuna.",
                        englishTranslation = "Indeed Allah chose Kinanah from the children of Ismail, Quraysh from Kinanah, Banu Hashim from Quraysh, and He chose me from Banu Hashim.",
                        reference = "Sahih Muslim 2276",
                        transliteration = "Innallaahas-tafaa Kinaanata min waladi Ismaa'eel, was-tafaa Qurayshan min Kinaanah..."
                    )
                ),
                reflectionUrdu = "Allah Ta'ala ke mansoobay insani samajh se buland hotay hain; jis ka intikhab Allah apnay deen ki khidmat ke liye karta hai, uski hifazat aur izzat ka zammah khud utha leta hai."
            ),
            BookPage(
                pageNumber = 3,
                titleUrdu = "Waqia-e-Feel: Kaba Ki Ghaibi Hifazat",
                titleEnglish = "The Elephant Event & Divine Protection of the Ka'bah",
                contentUrdu = """Nabi-e-Kareem ﷺ ki wiladat se sirf pachas ya pachpan din pehle 571 Esvi mein ek aisa azeem waqia pesh aaya jisne pooray Arab ko hila kar rakh diya. Yemen ke Habshi governor 'Abrahah' ne Sanaa mein ek aalishan girja-ghar (Al-Qullais) banwaya taakay Arab ke log Khana-e-Kaba ka hajj chhorr kar wahan aayein. Jab ek Arab ne is girjay ko na-paak kar diya toh Abrahah gussay se paagal ho gaya aur saath hazaar (60,000) ka lashkar aur kayi haathi—jin mein 'Mahmood' naam ka azeem haathi aage tha—le kar Khana-e-Kaba ko giraane chal pada.

Jab yeh lashkar Makkah ke qareeb pohancha toh Abrahah ne Hazrat Abdul Muttalib ke do so (200) oont qabzay mein le liye. Abdul Muttalib muzakirat ke liye gaye aur apnay oonton ka mutaliba kiya. Abrahah ne hairat se kaha: 'Main tumhara ghar (Kaba) girane aaya hoon aur tum oonton ki baat karte ho?' Abdul Muttalib ne tareekhi jawab diya: 'Main toh in oonton ka maalik hoon, aur is Ghar (Kaba) ka apna Maalik hai jo khud iski hifazat farmayega!'

Agli subah jab Abrahah ne haathiyon ko Kaba ki taraf rukh karwaya toh 'Mahmood' haathi zameen par baith gaya aur ek qadam aage na badha. Achanak samandar ki taraf se kaalay parindon (Ababeel) ke jhund aasmaan par chha gaye. Unki chonchon aur panjon mein chhoti chhoti kankariyan theen jo lashkar par barasne lageen. Dekhte hi dekhte Abrahah ki taqatwar fauj khai hue bhoosay ki tarah tabah-o-barbad ho gayi. Is saal ko 'Aam-ul-Feel' (Haathi Wala Saal) kaha gaya.""",
                contentEnglish = """Around fifty days before the Prophet's birth in 571 CE, Abrahah, the Abyssinian viceroy of Yemen, marched with 60,000 troops and massive war elephants to demolish the Ka'bah and divert pilgrims to his cathedral in Sanaa. When Abrahah seized Abdul-Muttalib's camels, the Makkah chief calmly declared: 'I am the lord of the camels; the House has its own Lord Who will defend it.' As the vanguard elephant knelt refusing to advance, flocks of birds (Ababil) pelted the invaders with stones of baked clay, reducing them to devoured straw.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "وَأَرْسَلَ عَلَيْهِمْ طَيْرًا أَبَابِيلَ ۝ تَرْمِيهِم بِحِجَارَةٍ مِّن سِجِّيلٍ ۝ فَجَعَلَهُمْ كَعَصْفٍ مَّأْكُولٍ",
                        romanUrduTranslation = "Aur un par jhund ke jhund parinday bhejay, jo un par paki hui mitti ke pathar barsatay thay, phir unhein khaaye hue bhoosay ki tarah kar diya.",
                        englishTranslation = "And He sent against them birds in flocks, striking them with stones of hard clay, and made them like eaten straw.",
                        reference = "Surah Al-Feel 105:3-5",
                        transliteration = "Wa arsala 'alayhim tayran abaabeel, tarmeehim bi-hijaaratim min sijjeel, fa-ja'alahum ka-'asfim ma'kool."
                    )
                ),
                reflectionUrdu = "Koi bhi duniyaavi taqat ya lashkar Allah Ta'ala ke muqaddas ghar aur Uske iraday ke samnay kuch haisiyat nahi rakhta."
            )
        )
    )

    val chapter3 = SeerahChapter(
        id = 3,
        part = BookPart.PRE_ISLAM,
        titleUrdu = "Wiladat-e-Ba-Sa'adat Aur Bachpan Ki Barkatein",
        titleEnglish = "The Blessed Birth & Miraculous Childhood",
        era = "Qabl-az-Nabuwwat",
        hijriPeriod = "571–579 Esvi",
        summaryUrdu = "Makkah mein noor-e-nabuwwat ka tulu, Hazrat Halima Saadia R.A ki daai-gari, Shaq-e-Sadr ka waqia, walidain ki judai aur dada o chacha ki muhabbat bhari kifalat.",
        pages = listOf(
            BookPage(
                pageNumber = 1,
                titleUrdu = "Noor-e-Nabuwwat Ka Zahoor",
                titleEnglish = "The Dawn of the Final Messenger",
                contentUrdu = """Aam-ul-Feel mein Peer (Monday) ki subah, 9 Rabi-ul-Awwal (tahqeeq ke mutabiq 20 ya 22 April 571 Esvi) ko Makkah Mukarramah mein Bani Hashim ke mohallay mein kainat ki sab se azeem aur muqaddas hasti, Sayyid-ul-Mursaleen Hazrat Muhammad Mustafa ﷺ ki wiladat-e-ba-sa'adat hui. Aap ﷺ ki paidaish se chand maah pehle hi waalid-e-mohtaram Hazrat Abdullah Madinah ke qareeb wafat paa chukay thay, is liye Aap ﷺ bachpan hi se yateem thay.

Aap ﷺ ki walida majida Hazrat Aminah ne bayaan farmaya ke wiladat ke waqt unse ek aisa noor nikla jis se Shaam ke door-daraaz mehalat roshan ho gaye. Yeh is baat ki khush-khabri thi ke ab insaniyat ko jahaalat aur shirk ki tareeki se nikaal kar tauheed aur hidayat ke noor ki taraf le janay wala Paighambar tashreef laa chuka hai.

Jab yeh mubarak khabar dada Hazrat Abdul Muttalib ko pohanchi toh unke chehray par khushi chha gayi. Woh fauran daudtay hue aaye, nawasay ko god mein utha kar Khana-e-Kaba ke andar le gaye, Allah Ta'ala ka shukr ada kiya, aur unka naam 'Muhammad' rakha—jis ke maani 'behadd tareef kiya hua' ke hain. Ahle Arab mein yeh naam us waqt aam nahi tha; Abdul Muttalib ne farmaya ke meri khwahish hai ke aasmaan aur zameen mein sab unki tareef karein.""",
                contentEnglish = """On Monday morning, 9th Rabi' al-Awwal in the Year of the Elephant (April 571 CE), Prophet Muhammad ﷺ was born in the quarter of Banu Hashim in Makkah. Having lost his father Abdullah before birth, he entered the world as an orphan destined for mercy. His mother Aminah beheld a radiant light illuminating the distant palaces of Syria. Overjoyed, his grandfather Abdul-Muttalib carried him into the Ka'bah, offered prayers of gratitude, and named him Muhammad ('the praised one'), a name rare among pre-Islamic Arabs.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "وَمَا أَرْسَلْنَاكَ إِلَّا رَحْمَةً لِّلْعَالَمِينَ",
                        romanUrduTranslation = "Aur (Aye Nabi) humne aap ko nahi bheja magar tamaam jahanon ke liye rehmat bana kar.",
                        englishTranslation = "And We have not sent you except as a mercy to the worlds.",
                        reference = "Surah Al-Anbiya 21:107",
                        transliteration = "Wa maa arsalnaaka illaa rahmatal lil-'aalameen."
                    )
                ),
                reflectionUrdu = "Nabi-e-Kareem ﷺ ki aamad ne sirf Arab nahi balkay qayamat tak aanay walay tamaam insano ke liye ilm, adl aur rehmat ka darwaza khol diya."
            ),
            BookPage(
                pageNumber = 2,
                titleUrdu = "Hazrat Halima Saadia (R.A) Aur Shaq-e-Sadr",
                titleEnglish = "Haleemah As-Sa'diyah & Purification of the Heart",
                contentUrdu = """Shahar ke shareef Arab khandanon ka riwaaj tha ke woh apnay bachon ko sehrai qabail ki daaiyon ke supurd karte thay, taakay bache khuli fiza mein sehat-mand parwarish paayein aur khalis, faseeh Arabi zabaan seekh sakein. Isi riwaaj ke tehat Qabeela Bani Sa'd ki aurtein Makkah aaeen, jin mein Hazrat Halima bint Abi Zuwayb (Razi Allahu Anha) bhi shamil theen. Qahat-saali ka zamana tha aur kisi bhi daai ne ek yateem bachay ko lena pasand na kiya kyunkay unhein baap ki taraf se bade inaam ki umeed na thi.

Hazrat Halima ne khali haath loutne ke bajaye is mubarak yateem bachay ko apni god mein le liya. Unhone khud gawaahi di ke jis lamhay Muhammad ﷺ unki god mein aaye, unki kamzor gadhi tez-raftaar ho gayi, unki oontni ke than doodh se bhar gaye aur jab woh apni sookhi zameen wali basti mein pohanchein toh unki bakriyan baqi sab se pehle sair ho kar wapas aati theen. Poore qabeelay ke log hairan reh gaye aur apnay charwaahon se kehte ke jahan Halima ki bakriyan charati hain wahin le jao.

Chaar ya paanch saal ki umr mein, jab Aap ﷺ Bani Sa'd ke maidaan mein khel rahe thay, Hazrat Jibreel (Alaihis Salam) tashreef laaye. Unhone Aap ﷺ ko zameen par lita kar seena-e-mubarak chaak kiya (Shaq-e-Sadr), dil-e-aqdas bahar nikala aur us mein se ek kaala lothra nikaal kar farmaya: 'Yeh tum mein se shaitan ka hissa tha.' Phir sone ke tasht mein Aab-e-Zamzam se dil ko dho kar wapas apni jagah par rakh diya. Is azeem ghaibi safai ne Rasoolullah ﷺ ko bachpan hi se nabuwwat ki amaanat ke liye tayyar farma diya.""",
                contentEnglish = """Following noble Arab custom of raising infants in the healthy desert air to acquire eloquent Arabic, Haleemah of Banu Sa'd took the orphaned infant when no other wet nurse would. Immediately, extraordinary blessings transformed her household: her frail mount outpaced the caravan, milk flowed abundantly, and her flocks thrived amidst barren drought. Around age four, Angel Gabriel gently opened the Prophet's chest, removed a clot declaring it Satan's share, washed his heart in a golden vessel with Zamzam water, and restored it.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "أَلَمْ نَشْرَحْ لَكَ صَدْرَكَ",
                        romanUrduTranslation = "Kya humne aap ki khatir aap ka seena khol nahi diya?",
                        englishTranslation = "Have We not expanded for you your chest?",
                        reference = "Surah Ash-Sharh 94:1",
                        transliteration = "Alam nashrah laka sadrak."
                    )
                ),
                reflectionUrdu = "Khuloos-e-niyyat se kisi yateem ya zaroorat-mand ka haath thamna insaan ke ghar aur zindagi mein bay-hisaab barkatein le aata hai."
            ),
            BookPage(
                pageNumber = 3,
                titleUrdu = "Walidain Ki Wafaat Aur Dada O Chacha Ki Kifalat",
                titleEnglish = "Bereavement & Loving Guardianship",
                contentUrdu = """Shaq-e-Sadr ke waqia ke baad Hazrat Halima ne khauf mehsoos kiya ke kahin bachay ko koi nuqsaan na pohanchay, is liye unhone Aap ﷺ ko hifazat se walida Hazrat Aminah ke supurd kar diya. Chheh (6) saal ki umr mein Hazrat Aminah apnay farzand aur wafaadaar kaneez Umm-e-Aiman ke saath Madinah (Yathrib) tashreef le gayeen taakay Aap ﷺ apnay waalid ki qabr dekh sakein aur nanihaal walon se mil sakein. Wapsi ke safar mein 'Abwa' ke maqam par Hazrat Aminah shadeed bimaar ho kar wafat paa gayeen aur wahin dafan huin.

Ab chheh saal ke Muhammad ﷺ maa aur baap dono ke saayay se mehroom ho kar Makkah wapas aaye. Dada Hazrat Abdul Muttalib ne Aap ﷺ ko apni jaan se zyada chaha. Khana-e-Kaba ke saayay mein unke liye khaas bichhauna lagaya jata tha, jis par kisi betay ko baithne ki ijazat na thi, magar chhotay Muhammad ﷺ aakar baith jaate toh Abdul Muttalib muhabbat se peeth par haath pherte aur kehte: 'Isay chhorr do, Allah ki qasam is bachay ki shaan bahut nirali hai!'

Sirf do saal baad, jab Aap ﷺ aath (8) saal ke hue, dada Abdul Muttalib bhi wafat paa gaye. Unhone marnay se pehle apnay potay ki zimmedari apnay farzand Abu Talib (jo Hazrat Abdullah ke sage bhai thay) ke supurd ki. Abu Talib ne ta-zindagi apnay bhatijay ko sagi aulad se barh kar pyar diya aur nabuwwat ke mushkil tareen daur mein chattan ban kar dushmanon ke aage datay rahay.""",
                contentEnglish = """After the heart purification, Haleemah lovingly returned the child to his mother Aminah. At age six, Aminah took him to visit his father's grave in Yathrib (Madinah). On the return journey at Abwa, Aminah fell ill and passed away, leaving young Muhammad fully orphaned in the care of faithful nursemaid Umm Aiman. His grandfather Abdul-Muttalib lavished extraordinary affection on him until passing away two years later. Guardianship then passed to uncle Abu Talib, who sheltered and championed his nephew loyally for over forty years.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "أَلَمْ يَجِدْكَ يَتِيمًا فَآوَىٰ ۝ وَوَجَدَكَ ضَالًّا فَهَدَىٰ",
                        romanUrduTranslation = "Kya Usne aap ko yateem na paaya phir aap ko panah di? Aur aap ko talaash mein paaya phir hidayat di?",
                        englishTranslation = "Did He not find you an orphan and give you refuge? And He found you seeking and guided you?",
                        reference = "Surah Ad-Duha 93:6-7",
                        transliteration = "Alam yajidka yateeman fa-aawaa, wa wajadaka daallan fa-hadaa."
                    )
                ),
                reflectionUrdu = "Aazmaishon aur mehroomiyon mein Allah Ta'ala apnay banday ko tanha nahi chhorta; woh har mushkil marhalay par meharban nigehbaan bhej deta hai."
            )
        )
    )

    val chapter4 = SeerahChapter(
        id = 4,
        part = BookPart.PRE_ISLAM,
        titleUrdu = "Jawani, Al-Ameen, Nikah Aur Kaba Ki Taameer",
        titleEnglish = "Youth, Al-Ameen, Marriage & Ka'bah Arbitration",
        era = "Qabl-az-Nabuwwat",
        hijriPeriod = "585–605 Esvi",
        summaryUrdu = "Hilf-ul-Fudool mein insaaf ka ehad, Al-Ameen aur As-Sadiq ke khitaab, Hazrat Khadijah R.A se nikah aur Hajr-e-Aswad ki tanseeb ka hikmat bhara faisla.",
        pages = listOf(
            BookPage(
                pageNumber = 1,
                titleUrdu = "Al-Ameen Aur Hilf-ul-Fudool Ka Muahida",
                titleEnglish = "The Trustworthy & The League of Virtues",
                contentUrdu = """Nabi-e-Kareem ﷺ ne apni jawani nihayat saaf-suthri, paakiza aur ba-waqaar guzari. Jabke Makkah ke aam naujawan sharaab, ghaflat aur lahv-o-la'b mein doobay rehte thay, Allah Ta'ala ne Aap ﷺ ko har burai aur but-parasti se mehfooz rakha. Aap ﷺ ki be-misaal sachaai, amaanat-daari aur narm-guftari ka pooray Makkah mein charcha tha, yahan tak ke khud dushman bhi Aap ﷺ ko 'As-Sadiq' (Sachcha) aur 'Al-Ameen' (Amaanat-daar) keh kar pukarte thay.

Us daur mein Harb-e-Fijar ke baad ahle Makkah ne mehsoos kiya ke shehar mein zulm aur be-insaafi ko rokne ke liye ek mazboot ittehad zaroori hai. Abdullah bin Jud'an ke ghar mein Banu Hashim, Banu Muttalib, Banu Asad aur deegar qabail ke sardaar jama hue aur ek qasam wala muahida kiya ke Makkah mein kisi bhi mazloom—chahe woh maqami ho ya pardesi—par zulm nahi hone diya jayega aur uska haq zalim se dilaya jayega. Is paakiza muahiday ko 'Hilf-ul-Fudool' kaha gaya.

Bees saal ke jawan Muhammad ﷺ ne is muahiday mein dil-o-jaan se shirkat ki. Baad mein elaan-e-nabuwwat ke zamane mein Aap ﷺ isay bade fakhr se yaad farmaya karte thay: 'Maine Abdullah bin Jud'an ke ghar ek aisay muahiday mein shirkat ki thi jo mujhe surkh oonton se bhi zyada azeez hai; agar aaj Islam ke daur mein bhi mujhe iski taraf bulaya jaye toh main zaroor labbaik kahunga!'""",
                contentEnglish = """Throughout his youth, Allah preserved Muhammad ﷺ from every corruption of pre-Islamic society. So renowned was his honesty and moral integrity that Makkah universally called him As-Sadiq (the Truthful) and Al-Ameen (the Trustworthy). At age twenty, after the Sacrilegious War, tribal elders gathered in the home of Abdullah bin Jud'an to swear the League of Virtues (Hilf al-Fudul), pledging to defend every oppressed resident or traveler against injustice. Years later, the Prophet ﷺ cherished it above precious red camels and declared he would honor such a pact even under Islam.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "وَإِنَّكَ لَعَلَىٰ خُلُقٍ عَظِيمٍ",
                        romanUrduTranslation = "Aur beshak aap buland tareen akhlaq ke darjay par faaiz hain.",
                        englishTranslation = "And indeed, you are of a great moral character.",
                        reference = "Surah Al-Qalam 68:4",
                        transliteration = "Wa innaka la'alaa khuluqin 'azeem."
                    )
                ),
                reflectionUrdu = "Kisi bhi samaj mein insaaf ki himayat aur mazloom ki awaaz banna insaniyat aur Islam ka sab se ahem farz hai."
            ),
            BookPage(
                pageNumber = 2,
                titleUrdu = "Safar-e-Shaam Aur Hazrat Khadijah (R.A) Se Nikah",
                titleEnglish = "Trade Journey to Syria & Marriage to Khadijah (R.A)",
                contentUrdu = """Jab Nabi-e-Kareem ﷺ ki umr pachchees (25) saal hui toh Makkah ki ek nihayat shareef, daulat-mand aur aqlmand khatoon Hazrat Khadijah bint Khuwaylid (Razi Allahu Anha) ne Aap ﷺ ki amaanat-daari ki shohrat sun kar apna tijarati maal Shaam le janay ki pesh-kash ki. Aap ﷺ ne is zimmedari ko qabool farmaya aur Hazrat Khadijah ke ghulam 'Maisarah' ke saath tijarat ke liye rawana hue.

Is safar mein aisi barkat aur diyanat-daari zahir hui ke pehle se kahin zyada munafa hasil hua. Wapsi par Maisarah ne Hazrat Khadijah ke samnay Aap ﷺ ke husn-e-akhlaq, sabr, sachai aur doosron se ba-izzat rawayye ki khul kar gawaahi di. In khubiyon se mutasir ho kar Hazrat Khadijah ne apni saheli Nafeesa ke zariye Aap ﷺ ko nikah ka paigham bheja. Chacha Abu Talib aur Khadijah ke chacha Amr bin Asad ki maujoodgi mein yeh mubarak nikah mun'aqid hua.

Us waqt Aap ﷺ ki umr pachchees (25) saal aur Hazrat Khadijah ki umr chaalees (40) saal thi. Yeh nikah nabuwwat ke intehaai mushkil maah o saal mein sab se bada sahara sabit hua. Hazrat Khadijah (R.A) 25 saal tak Rasoolullah ﷺ ki wahid rafeeqa-e-hayaat raheen; unke batan se Qasim, Zainab, Ruqayyah, Umm Kulthoom, Fatimah aur Abdullah paida hue.""",
                contentEnglish = """At age twenty-five, Muhammad ﷺ led a trade caravan to Syria for Khadijah bint Khuwaylid, a noble, prosperous, and discerning widow of Makkah. Her servant Maysarah witnessed Muhammad's peerless integrity, gentleness, and extraordinary honesty throughout the journey, while the venture yielded unmatched profits. Impressed by his character, Khadijah proposed marriage through her friend Nafeesah. Their blessed union at ages twenty-five and forty lasted twenty-five devoted years, producing all of the Prophet's children except Ibrahim.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "مَا أَبْدَلَنِي اللَّهُ عَزَّ وَجَلَّ خَيْرًا مِنْهَا",
                        romanUrduTranslation = "Allah Azza wa Jall ne mujhe Khadijah se behtar koi aur (biwi) ataa nahi farmai.",
                        englishTranslation = "Allah has not granted me anyone better than her.",
                        reference = "Musnad Ahmad 24864",
                        transliteration = "Maa abdalaniyallaahu 'azza wa jalla khayram minhaa."
                    )
                ),
                reflectionUrdu = "Humsafar ke intikhab mein daulat ya shohrat se zyada deen-daari, sachai aur behtareen akhlaq ko ahmiyat deni chahiye."
            ),
            BookPage(
                pageNumber = 3,
                titleUrdu = "Kaba Ki Taameer-e-Nau Aur Hajr-e-Aswad Ka Faisla",
                titleEnglish = "Reconstruction of the Ka'bah & Wisdom of Al-Ameen",
                contentUrdu = """Jab Nabi-e-Kareem ﷺ ki umr paintees (35) saal thi, Makkah mein shadid sailab aaya jis se Khana-e-Kaba ki deewarein kamzor ho gayeen. Quraish ne mashwara kar ke Baitullah ko naye siray se taameer karne ka faisla kiya aur shart rakhi ke is mein sirf halaal kamai lagai jayegi. Tamam qabail ne mil kar deewarein uthaeen, magar jab Hajr-e-Aswad (jannati siyah pathar) ko uske maqam par rakhne ki baari aayi toh sardaaron ke darmiyan shadid jhagda chhid gaya. Har qabeela chahta tha ke yeh azeem sharaf sirf usay milay; naujawanon ne khoon bharay pyalon mein haath daal kar marne marnay ki qasmein kha leen.

Paanch din tak talwarein khinchay rehne ke baad buzurgtareen sardaar Abu Umayyah bin Mughirah ne mashwara diya ke subah sab se pehle jo shakhs Masjid-e-Haram ke darwazay se dakhil ho, usi ko haakam (judge) bana liya jaye. Agli subah sab se pehle dakhil honay wali hasti Hazrat Muhammad Mustafa ﷺ thay. Unhein dekhte hi tamam qabail khushi se pukaar uthay: 'Yeh Al-Ameen hain! Yeh Muhammad hain! Hum inke faislay par khushi se raazi hain!'

Aap ﷺ ne nihayat hikmat se ek chaadar mangwai, Hajr-e-Aswad ko apne haathon se uske darmiyan rakha aur har qabeelay ke sardaar se farmaya ke woh chaadar ka ek kona pakar kar upar uthayein. Jab pathar apni jagah ke qareeb pohanch gaya toh Aap ﷺ ne khud aage barh kar apnay mubarak haathon se usay deewar mein nasab farma diya. Ek hi samajhdaari bharay faislay ne Arab ko aik bhayanak khoon-kharabay se bacha liya.""",
                contentEnglish = """When Muhammad ﷺ was thirty-five, floodwaters damaged the Ka'bah, prompting Quraysh to rebuild it using solely lawful earnings. A fierce dispute erupted over which clan would replace the sacred Black Stone, nearly triggering civil war. Elders agreed that the first person entering the Sanctuary next morning would arbitrate. When Muhammad ﷺ walked in, the crowd rejoiced: 'This is Al-Ameen! We accept his verdict!' He placed the Stone upon a cloak, had each clan chief lift an edge together, then lifted it into position with his own blessed hands—averting bloodshed through consummate wisdom.""",
                arabicQuotes = listOf(
                    ArabicQuote(
                        arabicText = "هَٰذَا الْأَمِينُ، رَضِينَا بِهِ، هَٰذَا مُحَمَّدٌ",
                        romanUrduTranslation = "Yeh Al-Ameen hain, hum inke faislay par raazi hain; yeh Muhammad hain!",
                        englishTranslation = "This is the Trustworthy one! We are pleased with him; this is Muhammad!",
                        reference = "Seerat Ibn Hisham 1/196",
                        transliteration = "Haazal Ameen, radeenaa bih, haazaa Muhammad."
                    )
                ),
                reflectionUrdu = "Gussa aur zid se bade maslay ulajh jaatay hain, jabke hikmat, insaaf aur sab ko shaamil karne ki soch badi se badi jang ko rok deti hai."
            )
        )
    )
}
