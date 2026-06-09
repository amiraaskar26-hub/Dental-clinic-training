package com.example.data

object PrepopulatedData {
    val topics: List<Topic> = listOf(
        // === SECTION 1: FOUNDATIONS ===
        Topic(
            id = "fnd_anatomy",
            name = "Dental Anatomy",
            section = Section.FOUNDATIONS,
            categoryName = null,
            overviewEn = "Study of the development, morphology, and clinical function of human teeth, including the outer enamel, inner dentin, pulp cavity, and root cementum.",
            overviewAr = "دراسة نشوء شكل ووظيفة الأسنان البشرية، بما في ذلك طبقة المينا الخارجية (enamel)، والعاج الداخلي (dentin)، وتجويف العصب (pulp)، وملاط الجذور (cementum).",
            toolsEn = listOf("Anatomical teeth charts", "3D crown models", "Cheek retractors", "Mouth mirror", "Dental explorer"),
            toolsAr = listOf("لوحات تشريح الأسنان", "نماذج ثلاثية الأبعاد للتاج", "مبعد الخدود (Cheek retractors)", "مرآة الفم (Mouth mirror)", "مستكشف الأسنان (Dental explorer)"),
            prepEn = listOf("Position anatomical charts or 3D crown models ready for demonstration", "Prepare mouth mirrors, explorer, and primary diagnostic tray for the dentist"),
            prepAr = listOf("تجهيز لوحات تشريح الأسنان أو نماذج التاج ثلاثية الأبعاد للعرض مع المريض", "تحضير مرايا الفم والمستكشف وصينية التشخيص الأولية لطبيب الأسنان"),
            stepsEn = listOf("Present anatomical structures to the patient under the dentist's direction", "Help dentist explain pulp/enamel levels using dental models", "Assist with intraoral camera to show specific quadrants and pathology"),
            stepsAr = listOf("عرض الهياكل التشريحية للمريض بتوجيه من طبيب الأسنان", "مساعدة طبيب الأسنان في شرح مستويات العصب والمينا باستخدام النماذج التعليمية", "المساعدة في تشغيل الكاميرا داخل الفم (intraoral camera) لتوضيح الأرباع المصابة")
        ),
        Topic(
            id = "fnd_dentition",
            name = "Dentition Types",
            section = Section.FOUNDATIONS,
            categoryName = null,
            overviewEn = "Understanding the transition from primary (deciduous) dentition (20 teeth) to permanent adult dentition (32 teeth), eruption schedules, and universal tooth numbering systems.",
            overviewAr = "فهم مرحلة الانتقال من الأسنان اللبنية (deciduous) البالغ عددها 20 سنًا إلى الأسنان الدائمة للبالغين (permanent) البالغ عددها 32 سنًا، وجداول بزوغها، وأنظمة الترقيم العالمية.",
            toolsEn = listOf("Pediatric dental charts", "Adult typodont models", "Permanent dental probes", "Universal charting markers"),
            toolsAr = listOf("مخططات أسنان الأطفال", "نماذج أسنان البالغين (typodont)", "مجسات الأسنان الدائمة", "أقلام تعليم المخططات العالمية"),
            prepEn = listOf("Adjust patient chair height and safety positioning", "Load the pediatric or adult layout in the electronic health record (EHR) charting module", "Lay out color-coded mirrors and dental probes"),
            prepAr = listOf("ضبط ارتفاع كرسي المريض ووضعية الأمان الملائمة", "تحميل مخطط أسنان الأطفال أو البالغين في نظام السجل الطبي الإلكتروني (EHR)", "ترتيب المرايا الملونة ومجسات الأسنان المخصصة للفحص"),
            stepsEn = listOf("Actively record erupted, missing, and decayed teeth in the EHR during dentist call-out", "Comfort pediatric patients using friendly language and modeling", "Validate tooth numbers prior to any planned extraction or restoration request"),
            stepsAr = listOf("تسجيل الأسنان البازغة والمفقودة والتالفة في السجل الإلكتروني فورًا أثناء فحص الطبيب", "تهدئة المرضى الأطفال باستخدام لغة مبسطة ومحببة وشرح لطيف", "التحقق من أرقام ومواقع الأسنان بدقة قبل البدء بأي إجراء خلع أو ترميم مخطط له")
        ),
        Topic(
            id = "fnd_terminology",
            name = "Dental Terminology",
            section = Section.FOUNDATIONS,
            categoryName = null,
            overviewEn = "Essential anatomical directional markings and surfaces used in daily charting and clinical surgery: Mesial, Distal, Occlusal, Incisal, Facial/Buccal, Lingual, and Labial.",
            overviewAr = "الاتجاهات والأسطح التشريحية الأساسية المستخدمة يوميًا في التخطيط والعمليات الجراحية: Mesial (الأنسي)، Distal (الوحشي)، Occlusal (الإطباقي)، Incisal (القاطع)، Facial/Buccal (الدهليزي)، و Lingual (اللساني).",
            toolsEn = listOf("Quadrant charting software", "Reference templates", "Color-coded dual indicators", "Aesthetic plastic typodont"),
            toolsAr = listOf("برنامج تسجيل أرباع الأسنان", "نماذج مراجعة المصطلحات السريعة", "مؤشرات ثنائية ملونة", "نموذج فم بلاستيكي تفاعلي"),
            prepEn = listOf("Log in to the digital charting workspace on the operatory screen", "Place clean reference charts within eyesight to assist during complex charting", "Ensure standard sterile diagnostic instrumentation is ready"),
            prepAr = listOf("تسجيل الدخول إلى برنامج تخطيط الأسنان الرقمي على شاشة العيادة", "وضع مخططات مرجعية نظيفة في مستوى النظر للمساعدة أثناء التسجيلات المعقدة", "التأكد من جاهزية أدوات التشخيص المعقمة المعتادة"),
            stepsEn = listOf("Listen closely to the dentist's rapid multi-surface tooth declarations", "Document exact caries positions (e.g. MOD for Mesial-Occlusal-Distal) instantly on the active digital chart", "Repeat clinical instructions to confirm correct notation and patient safety"),
            stepsAr = listOf("الاستماع بتركيز تام لتصريحات طبيب الأسنان السريعة بشأن أسطح الأسنان المصابة", "توثيق مواقع التسوس بدقة (مثل MOD لـ Mesial-Occlusal-Distal) على الشاشة الرقمية فورًا", "تكرار التوجيهات الطبية للتأكد من صحة التدوين وسلامة المريض المتبعة")
        ),
        Topic(
            id = "fnd_infection",
            name = "Infection Control",
            section = Section.FOUNDATIONS,
            categoryName = null,
            overviewEn = "Rigorous sanitation protocols crucial to eliminate cross-contamination: disinfection of environmental surfaces, autoclave chemical indicator checks, and correct usage of PPE.",
            overviewAr = "بروتوكولات التطهير الصارمة لمنع انتقال العدوى: تعقيم الأسطح البيئية، فحص مؤشرات الأوتوكلاف الكيميائية (autoclave)، والاستخدام الصحيح لمعدات الحماية الشخصية (PPE).",
            toolsEn = listOf("High-level surface disinfectants", "Ultrasonic cleaner bath", "Autoclave sterilizer", "Chemical sterilization pouches", "Enzymatic cleaner", "PPE (N95 mask, gloves, face shield, gown)"),
            toolsAr = listOf("مطهرات أسطح عالية الكفاءة", "جهاز التنظيف بالموجات فوق الصوتية (Ultrasonic)", "جهاز التعقيم البخاري (Autoclave)", "أكياس التعقيم المزودة بمؤشرات", "منظف إنزيمي", "أدوات الحماية (كمامة N95، قفازات، درع وجه، مريول جراحي)"),
            prepEn = listOf("Retrieve steam sterilization pouches and indicators", "Wipe down the entire dental chair unit with high-velocity disinfectant sprays between patients", "Apply fresh plastic barriers to high-touch zones: chair handles, light switch, and tubing"),
            prepAr = listOf("إحضار أكياس التعقيم ومؤشراتها الكيميائية المعتمدة للدفعة", "مسح كرسي الأسنان بالكامل بمطهر عالي الفعالية بين المرضى", "تركيب حواجز بلاستيكية جديدة على الأماكن الأكثر تلامسًا: مقابض الكرسي، مفتاح الضوء، والخراطيم"),
            stepsEn = listOf("Pre-soak used contaminated instruments in enzymatic solution to dissolve proteins", "Load instruments into ultrasonic cleaner, rinse, dry thoroughly, and seal inside indicator pouches", "Execute autoclave cycle at 134°C (273°F), verify indicator color shift, and store sterile instruments safely"),
            stepsAr = listOf("نقع الأدوات المتسخة مسبقًا في محاليل إنزيمية لتفكيك البروتينات", "وضع الأدوات في جهاز الـ Ultrasonic، ثم شطفها وتجفيفها جيدًا وتغليفها بأكياس التعقيم", "تشغيل دورة الأوتوكلاف عند 134 درجة مئوية، ومراقبة تغير لون المؤشر، وتخزينها في خزائن معقمة")
        ),
        Topic(
            id = "fnd_unit",
            name = "Dental Unit Fundamentals",
            section = Section.FOUNDATIONS,
            categoryName = null,
            overviewEn = "Operation and upkeep of the primary dental treatment unit, including the High-Volume Evacuator (HVE), saliva ejector, multi-function syringe, water lines, and operative illumination.",
            overviewAr = "تشغيل وصيانة وحدة علاج الأسنان الرئيسية (كرسي العيادة): الشفاط عالي الحجم (HVE)، شفاط اللعاب، السرنجة ثلاثية الوظائف، خطوط المياه، وإضاءة العمل البؤرية.",
            toolsEn = listOf("Disposable saliva ejector tips", "HVE suction tips", "Air-water syringe metal/plastic tips", "Antimicrobial suction line flusher", "Water line filtration cartridges"),
            toolsAr = listOf("رؤوس شفاط اللعاب الأحادية", "رؤوس الشفاط عالي الضغط (HVE)", "رؤوس سرنجة الهواء والماء", "سائل غسيل خطوط الشفط المضاد للميكروبات", "مرشحات خطوط المياه"),
            prepEn = listOf("Flush water lines for 2 minutes at morning start to purge biofilm", "Affix high-velocity suction tips and disposable saliva ejector hoses", "Position the light and verify foot rheostat controller response"),
            prepAr = listOf("تشغيل خطوط المياه لمدة دقيقتين صباحًا للتخلص من الطبقة الحيوية الراكدة (biofilm)", "تركيب رؤوس الشفط عالية الحجم وخراطيم شفاط اللعاب الأحادية الاستخدام", "توجيه ذراع الإضاءة والتأكد من استجابة دواسة الكرسي (rheostat)"),
            stepsEn = listOf("Position suction tips strategically in the buccal vestibules or sublingually without blocking the dentist's view", "Utilize the air-water syringe spray continuously to keep the dentist's intraoral mirror clean and fog-free", "Post-procedure, flush both suction channels with enzymatic line cleanser for 30 seconds"),
            stepsAr = listOf("وضع رؤوس الشفط بذكاء في دهليز الفم أو تحت اللسان دون إعاقة رؤية الطبيب المعالج", "استخدام رذاذ سرنجة الهواء والماء بشكل مستمر لإزالة الضباب والماء من مرآة طبيب الأسنان", "بعد انتهاء الإجراء، غسل قنوات الشفط بمادة منظفة إنزيمية مخصصة لمدة 30 ثانية")
        ),
        Topic(
            id = "fnd_instruments",
            name = "Basic Dental Instruments",
            section = Section.FOUNDATIONS,
            categoryName = null,
            overviewEn = "Deep familiarity with the components of the standard diagnostic dental kit (the 'triple-one' tray setup): mouth mirror, explorer, periodontal probe, and safety cotton pliers.",
            overviewAr = "المعرفة التامة بمكونات صينية الفحص والتشخيص القياسية في العيادة (triple-one): مرآة الفم (mouth mirror)، المستكشف (explorer)، مسبار اللثة (probe)، وملقط القطن (pliers).",
            toolsEn = listOf("Mouth mirror (front-surface)", "Explorer (shepherd's hook)", "Periodontal probe (Millimetric markings)", "Cotton forceps / pliers", "Sterility indicator cassettes"),
            toolsAr = listOf("مرآة الفم (ذات السطح الأمامي المعاكس)", "المستكشف (Explorer)", "مسبار اللثة القياسي (علامات مليمترية)", "ملقط قطن طبي جراحي", "كاسيت تعقيم الأدوات"),
            prepEn = listOf("Position sterilized cassette containing the diagnostic kit on the neat bracket table", "Open package with sterile gloves to prevent touch pollution", "Ensure clean cotton rolls and gauze pads are pre-arranged on the tray setup"),
            prepAr = listOf("وضع كاسيت الأدوات المعقم الذي يحتوي على مجموعة التشخيص على طاولة العيادة النظيفة", "فتح الكيس بقفازات معقمة لحماية الأدوات من التلوث باللمس", "ترتيب لفافات القطن وقطع الشاش المعقمة وتوزيعها بدقة على الصينية"),
            stepsEn = listOf("Execute flawless tool transfers to the dentist's hands, placing the active working tip in the correct clinical orientation", "Maintain clean instrument tips throughout, wiping debris off with sterile alcohol-soaked gauze", "Pre-clean items after the appointment, loading them back into designated cassette molds"),
            stepsAr = listOf("تقديم الأدوات بطريقة صحيحة ليد الطبيب، مع توجيه الرأس الفعال للأداة نحو السن المعالج", "المحافظة على نظافة رؤوس الأدوات خلال الجلسة بمسحها بشاش معقم مبلل بالكحول", "تنظيف الأدوات مبدئيًا بعد انتهاء الموعد، وإعادة صفها في قوالب الكاسيت المحددة")
        ),
        Topic(
            id = "fnd_xray",
            name = "X-Ray Fundamentals",
            section = Section.FOUNDATIONS,
            categoryName = null,
            overviewEn = "Understanding intraoral radiography techniques (Periapical, Bitewing), digital sensor barrier wrapping, collimator targeting rings, and radiation protection measures.",
            overviewAr = "فهم طرق تصوير الأشعة داخل الفم (الذروية Periapical، والإطباقية Bitewing)، وتغليف مستشعر الأشعة الرقمي، وحلقات توجيه الأشعة، والوقاية من الإشعاع.",
            toolsEn = listOf("X-ray tube head", "Digital sensor (Size 1 or 2)", "Lead apron with integrated thyroid collar", "Rinn XCP positioning rings/arms", "Disposable sensor protective barriers"),
            toolsAr = listOf("رأس أنبوب الأشعة السينية", "حساس رقمي (Size 1 / 2)", "مريلة رصاص واقية مزودة بطوق للغدة الدرقية", "حلقات وأذرع توجيه الأشعة (Rinn XCP)", "أغلفة بلاستيكية واقية للحساس أحادية الاستخدام"),
            prepEn = listOf("Wrap the expensive digital sensor in tight sanitary barrier sleeves", "Select target Rinn ring: yellow (posterior), blue (anterior), red (bitewing)", "Securely drape the patient with the heavy lead apron and thyroid shield"),
            prepAr = listOf("تغليف المستشعر الرقمي الثمين بغلاف حماية بلاستيكي نظيف ومشدود", "تجهيز حلقة التوجيه المناسب: صفراء (للخلفية)، زرقاء (للأمامية)، حمراء (الإطباقية Bitewing)", "إلباس المريض مريلة الرصاص الثقيلة للتوافق مع شروط حماية الغدة الدرقية"),
            stepsEn = listOf("Insert sensor into the holder bite-block, guide the patient to bite slowly, and align the PID tube parallel to the Rinn ring", "Step outside the room behind the safety radiation barrier wall immediately", "Trigger the exposure, return to retrieve the sensor carefully, disinfect, and verify digital image on monitor"),
            stepsAr = listOf("وضع الحساس في قبضة العض المخصصة، وتوجيه المريض للعض بهدوء، ومحاذاة أنبوب الأشعة مع الحلقة", "الخروج فورًا من الغرفة والوقوف خلف جدار الحماية من الإشعاع المصمم لذلك", "تفعيل زر التعريد للأشعة، ثم العودة لإخراج الحساس بحذر وتطهيره والتحقق من ظهور الصورة الرقمية")
        ),

        // === SECTION 2: CLINICAL PROCEDURES ===
        // 1. Operative Dentistry
        Topic(
            id = "op_anterior",
            name = "Composite Anterior Fillings",
            section = Section.CLINICAL,
            categoryName = "Operative Dentistry",
            overviewEn = "Aesthetic restoration of incisor or canine teeth (Class III, IV, or V cavities) employing color-matched direct composite resin to regain natural structure.",
            overviewAr = "ترميم وتجميل الأسنان الأمامية (قواطع وأنياب من الفئة الثالثة والرابعة والخامسة) باستخدام حشوة الكومبوزيت المباشرة الملائمة للون السن لاستعادة شكلها الطبيعي.",
            toolsEn = listOf("High-speed and low-speed handpieces", "Acid-etch gel (37% Phosphoric acid)", "Dentin bonding adhesive", "Shade guide template", "Composite resin gun & composite capsules", "Mylar strip (celluloid matrix)", "Plastic wooden wedges", "LED curing light", "Composite sculpting hand tools", "Polishing strips & finishing points"),
            toolsAr = listOf("قبضة توربين سريعة وقبضة بطيئة (Handpieces)", "حمض الفوسفوريك للتخريش (Acid-etch gel 37%)", "لاصق العاج والمينا (Bond)", "دليل اختيار تدرج الألوان (Shade guide)", "مسدس كبسولات الكومبوزيت", "شريط مايلر الشفاف (Mylar matrix strip)", "أوتاد بلاستيكية أو خشبية (Wedges)", "جهاز مصلب الضوء (LED curing light)", "أدوات تشكيل الكومبوزيت اليدوية", "أشرطة تلميع ورؤوس إنهاء دقيقة"),
            prepEn = listOf("Help clinician select the matching shade under normal room light before tooth dehydration", "Assemble high-speed turbine with primary preparation carbide/diamond burs", "Lay out Mylar strips, wedges, bonding well, and microbrush handles"),
            prepAr = listOf("مساعدة الطبيب في ملاءمة تدرج لون السن المناسب تحت الضوء الطبيعي للغرفة قبل جفاف السن", "تركيب سنابل ألماسية وتجهيز القبضة السريعة لتجوف التسوس الأولية", "تحضير مصفوفات مايلر، والأوتاد المخصصة، ووعاء اللاصق الصغير وفرش المايكروبروش"),
            stepsEn = listOf("Provide local anesthetic syringe and implement high-volume suction to control saliva", "Transfer etchant gel (37% phosphoric acid) to etch enamel, then rinse with water and dry thoroughly", "Apply dental bond adhesive and trigger curing light for 10-20 seconds", "Deliver shade-matched composite increments and assist with the curing light for 20 seconds per layer", "Pass composite polishing discs, cups, or diamond finishing points for exact margin detailing"),
            stepsAr = listOf("تقديم حقنة المخدر الموضعي وتفعيل الشفاط عالي الضغط لمنع اللعاب طوال الوقت", "تمرير سائل التخريش لتخشين السطح، ثم الشطف السريع بالماء والتجفيف الجيد", "تمرير لاصق البوند واستخدام جهاز التصليب الضوئي لمدة 10-20 ثانية", "تقديم طبقات الكومبوزيت تدريجيًا وتصليب كل طبقة بالضوء لمدة 20 ثانية", "تقديم أقراص وأقماع التلميع لنحت حواف السن بشكل طبيعي وجذاب")
        ),
        Topic(
            id = "op_posterior",
            name = "Composite Posterior Fillings",
            section = Section.CLINICAL,
            categoryName = "Operative Dentistry",
            overviewEn = "Structural restoration of deep dental cavities in premolar or molar teeth (Class I or II) using tough packable composite resin designed to withstand high mastication pressures.",
            overviewAr = "ترميم وظيفي للتسوسات العميقة في الضواحك والأضراس الخلفية (Class I / II) باستخدام راتنج الكومبوزيت القوي والمصمم لتحمل قوى المضغ العالية.",
            toolsEn = listOf("High-speed and low-speed handpieces", "Carbide cavity-prep burs", "Sectional matrix bands (Palodent/Garrison)", "Interproximal wedges", "Matrix retaining forceps & tension rings", "Acid-etch and dental bond adhesive", "Packable & flowable composite resins", "Double-ended composite condenser", "LED curing light", "Articulating carbon papers", "Check occlusion fine-finishing burs"),
            toolsAr = listOf("القبب السريعة والبطيئة ورؤوس السنابل", "سنابل كاربايد لإزالة التسوس بحذر", "مصفوفات مقطعية خلفية (Sectional bands)", "أوتاد مرنة بين الأسنان", "ملاقط وحلقات شد مرنة (Tension rings)", "سائل حمض التخريش واللاصق المعتمد", "مواد الكومبوزيت عالية الكثافة والسيولة", "مكثف حشوات ثنائي الأطراف", "جهاز التجفيف الضوئي LED", "ورق عض كربوني لقياس الارتفاع (Articulating)", "سنابل تنعيم وتشكيل الإطباق خلفية"),
            prepEn = listOf("Pre-assemble sectional matrix clamps, wedges, and appropriate ring sizes", "Insert cavity preparations burs into the turbine handpiece lines", "Set up packable composite resin caps and flowable composite tubes"),
            prepAr = listOf("تركيب المنظومة المقطعية: مصفوفات، أوتاد، وحلقات شد ملائمة لعرض الضرس", "تجهيز قبضات السنابل الدوارة وتجهيز رأس سنابل الكاربايد الحافرة", "ترتيب كبسولات الكومبوزيت عالية الكثافة وسرنقات الكومبوزيت السائل"),
            stepsEn = listOf("Provide isolation (rubber dam) and suction water spray during tooth drill prep", "Help seat the custom sectional matrix band and interproximal wedge to reconstruct proximal wall contact", "Transfer etchant (15s) and bond (apply with microbrush, then cure)", "Hand packable composite resin, deliver hand condenser, and perform extensive polymer curing layers", "Verify proper occlusion utilizing articulating paper, and assist with finishing diamond burs to eliminate high points"),
            stepsAr = listOf("المساعدة في تركيب غطاء عزل اللعاب (Rubber dam) وتشغيل الشفاط عالي الضغط لشفط رذاذ الماء", "وضع مصفوفة الشد المقطعية لحماية السن المجاور وبناء الجدار الفاصل الجديد بدقة", "تمرير حمض التخريش (15 ثانية) ثم البوند المطور وتصليبه بالضوء", "تقديم الكومبوزيت وأدوات التكثيف اليدوية وتوفير تصليب ضوئي شامل ومتكرر", "فحص إطباق الأسنان بواسطة ورق العض الكرتوني، مع توفير سنابل إزالة الارتفاعات الزائدة")
        ),
        Topic(
            id = "op_veneers",
            name = "Composite Veneers",
            section = Section.CLINICAL,
            categoryName = "Operative Dentistry",
            overviewEn = "Direct cosmetic enhancements performed by sculpting high-aesthetic composite resin layers directly onto teeth facial facades to correct chips, gaps, or dark stains.",
            overviewAr = "إجراء تجميلي مباشر يتم من خلاله تشكيل طبقات كومبوزيت تجميلية فائقة النقاء على الواجهة الأمامية للأسنان لتصحيح التشققات، الفراغات، أو التصبغات الداكنة.",
            toolsEn = listOf("Ultra-fine diamond finishing burs", "Composite heating/warming device", "Aesthetic composite shade kit", "OptiDisc or Sof-Lex polishing wheels", "Polishing paste (Aluminum oxide)", "Flexible silicone points", "Contouring scalpels / strip matrices"),
            toolsAr = listOf("سنابل إنهاء ناعمة جدًا", "جهاز تدفئة الكومبوزيت لليونة أكبر", "مجموعة ألوان الكومبوزيت التجميلية الفائقة", "أقراص تلميع Sof-Lex الدوارة", "معجون تلميع ناعم (أكسيد الألومنيوم)", "أقماع السيليكون المرنة", "مشرط تشذيب دقيق ومصفوفات شريطية"),
            prepEn = listOf("Select high-translucency enamel and opaque dentin composite shades with dentist", "Preheat composite capsules in warmers to enhance dental manipulation characteristics", "Arrange the complete surface polishing discs and paste assemblies"),
            prepAr = listOf("تحديد درجات شفافية المينا والكومبوزيت المعتم مع طبيب الأسنان تحت الإضاءة المعتمدة", "تدفئة كبسولات حشوة الكومبوزيت مسبقًا في المسخن المخصص لزيادة انسيابيتها وحياكتها", "تنسيق مجموعة كاملة من أقراص التلميع الدوارة ومعجون تلميع أكسيد الألمنيوم"),
            stepsEn = listOf("Verify thorough tooth surface cleanup with pumice paste and maintain water spray control", "Apply acid etchant and bonding system with absolute microbrush precision", "Assist the dentist as they sculpt thin veneer contours, light-curing individual layer sections", "Utilize descending-grit polishing discs and diamond pastes to produce a natural enamelesque high-gloss shine"),
            stepsAr = listOf("التحقق من تنظيف سطح السن بالكامل بمعجون البوميس وإبقاء رذاذ الماء تحت السيطرة للغسيل", "تطبيق حمض التخريش ونظام الترابط بالبوند الدقيق باستخدام فرشاة المايكروبروش بدقة بالغة", "مساعدة الطبيب في نحت طبقات القشرة الرقيقة للغاية وتوفير التصلب الضوئي للجوانب", "استخدام أقراص التلميع متدرجة الخشونة ومعجون الألماس المطور للحصول على مظهر لامع طبيعي")
        ),

        // 2. Endodontics
        Topic(
            id = "endo_rct",
            name = "Root Canal Treatment",
            section = Section.CLINICAL,
            categoryName = "Endodontics",
            overviewEn = "Removal of infected pulp tissue from the root canal system, detailed mechanical scaling, disinfection, and full sealer obturation with Gutta-Percha.",
            overviewAr = "إزالة أنسجة لب السن المصابة والملتهبة من داخل قنوات الجذور، ثم تطهيرها وتوسيعها آليًا وحشوها بالكامل بـ Gutta-Percha والمادة السادة.",
            toolsEn = listOf("Endodontic rotary file system", "Endodontic handpiece (low speed / torque-controlled)", "Electronic apex locator", "Irrigation syringes (Sodium Hypochlorite - NaOCl)", "Paper points (Sterile canal drying)", "Gutta-Percha points (matched to files)", "Root canal sealant paste (Epoxy-resin or bioceramic)", "Endodontic spreaders / pluggers", "System-B or heating gutta-percha cutter"),
            toolsAr = listOf("منظومة ملفات قنوات الجذور الدوارة (Rotary files)", "مقبض محرك قنوات الجذر منخفض السرعة ذو العزم المحدد", "جهاز قياس طول الجذور الإلكتروني (Apex locator)", "سرنجات غسيل مرنة بقنوات مغلقة (Sodium Hypochlorite - NaOCl)", "أقماع ورقية لتجفيف القنوات (Paper points)", "أقماع جوتا بيرشا (Gutta-Percha)", "معجون إلصاق قنوات الجذور بيوسيراميك", "مكثفات قنوات الجذور العميقة اليدوية", "جهاز قطع وحرق الجوتا بيرشا الحراري"),
            prepEn = listOf("Verify operational status of Apex locator battery and rotary engine handpiece connections", "Draw sterile Sodium Hypochlorite (NaOCl) into designated safety side-port needle syringes", "Sequence sterile rotary NiTi files by size on a foam endo block"),
            prepAr = listOf("التحقق من كفاءة بطارية جهاز الـ Apex ومن توصيل محرك الروتاري وسرعات العمل", "سحب محلول هيبوكلوريت الصوديوم المعقم في سرنجات الشطف الجانبية المأمونة لمنع الحوادث", "ترتيب ملفات النيكل تايتانيوم (NiTi) المعقمة حسب مقاسات التوسيع على لوح إسفنجي مخصص"),
            stepsEn = listOf("Secure safe isolate field using the rubber dam setup to block oral fluid entry", "Pass endodontic access burs, retrieve root canal explorer, and measure active file depth with electronic apex locator", "Vigorously flush canals with NaOCl solution during filing, taking great care to manage splatter risks", "Deliver dry paper points, mix epoxy-resin sealer, hand gutta-percha cones, and assist with thermal cut-off tools"),
            stepsAr = listOf("تثبيت عازل المطاط (rubber dam) للحصول على جفاف وضمان عدم بلع المريض للمواد", "تمرير سنابل العبور، وتقديم مستكشف الجذور، وتأكيد أطوال العمل عبر جهاز الـ Apex locator", "شطف القنوات باستمرار وبحذر عالي بمحلول هيبوكلوريت الصوديوم أثناء توسيع القناة الدوار", "تقديم الأقماع الورقية المجففة، خلط المعجون الساد، رص أقماع الجوتا بيرشا، والمساعدة بقطاعة الحرارة")
        ),
        Topic(
            id = "endo_retreat",
            name = "Retreatment",
            section = Section.CLINICAL,
            categoryName = "Endodontics",
            overviewEn = "Removing compromised gutta-percha filling materials from a failing root canal treatment database, deep disinfection, and re-obturation of the apex.",
            overviewAr = "إزالة حشوة الجوتا بيرشا القديمة والملوثة من قنوات جذور فاشلة، وإعادة تطهير المنظومة بالكامل، وحشوها مجددًا لإنقاذ السن.",
            toolsEn = listOf("Gutta-Percha softening solvent (Chloroform or D-limonene oil)", "Specialized retreatment rotary files (e.g. ProTaper D1, D2, D3)", "Hand K-files & Hedstrom files", "Sodium Hypochlorite (NaOCl) / EDTA irrigant", "Micro-debraider loop", "Gutta-percha pluggers & root filling accessories"),
            toolsAr = listOf("مذيب حشوة الجذور الملين (كلوروفورم أو زيت البرتقال الليمونين)", "ملفات الروتاري الخاصة بالإزالة (ProTaper D1/D2/D3)", "ملفات يدوية K-files و Hedstrom", "سوائل الشطف الملحية EDTA وهيبوكلوريت الصوديوم", "منظف القنوات الدقيق", "مكثفات الجوتا بيرشا المخصصة لإعادة الحشو"),
            prepEn = listOf("Pour gutta-percha softening solvent solution into a glass dappen dish", "Mount specific retreatment extraction files onto the rotary motor handpiece", "Arrange extra sterile papers points and irrigation syringes on the tool tray"),
            prepAr = listOf("صب سائل إذابة حشوة الجذر (الكلوروفورم) في طبق دابن زجاجي آمن", "تركيب ملفات الإزالة والروتاري المتدرجة على قبضة المحرك قليل الدوران", "ترتيب كميات إضافية من أقماع التجفيف الورقية المعقمة وسرنجات المحاليل المطهرة"),
            stepsEn = listOf("Apply absolute rubber dam isolation and pass access burs to isolate old seal crowns", "Deliver a microbrush drop of solvent to soften gutta-percha inside canals", "Hand retreatment files to gather out softened material, and use continuous suction to remove toxic fumes and debris", "Assist with deep calcium hydroxide medication placement, or final re-obturation processing"),
            stepsAr = listOf("تركيب العازل المطاطي بالكامل وتمرير سنابل فتح الوصول للتاج القديم وحمايته", "تمرير قطرات من المذيب باستخدام فرشاة المايكروبروش لترطيب وتليين الجوتا بيرشا القديمة", "تقديم ملفات الإزالة لسحب الحشوة اللينة المتراكمة، مع استخدام سحب قوي للروائح الكريهة والمخلفات", "مساعدة الطبيب في تطبيق محلول هيدروكسيد الكالسيوم المطهر، أو إنهاء عملية إعادة الحشو النهائية")
        ),

        // 3. Crowns & Prosthodontics
        Topic(
            id = "pros_crown",
            name = "Crowns & Prosthodontics",
            section = Section.CLINICAL,
            categoryName = "Crowns & Prosthodontics",
            overviewEn = "Detailed tooth preparation for placing protective ceramic crowns or bridges, including tissue retraction spacing, physical or digital impressions, and temporary crown fabrication.",
            overviewAr = "تحضير وبرد السن بالكامل لاستيعاب التيجان الخزفية أو الجسور الواقية، بما في ذلك إبعاد اللثة، أخذ الطبعات أو المسح الرقمي، وتثبيت التاج المؤقت.",
            toolsEn = listOf("Tapered chamfer diamond burs (prep crown margins)", "Gingival retraction cord", "Hemostatic astringent solution (Aluminum chloride)", "Addition-silicone (PVS) impression tray gun", "Digital intraoral scanning wand", "Polycarbonate or acrylic temporary crown shells", "Temporary crown polymer resin", "Flowable composite / temporary luting cement", "Scaler instrument (for cement cleanup)"),
            toolsAr = listOf("سنابل التحضير الألماسية ذات الحواف المحددة", "خيوط إبعاد اللثة (Retraction cord)", "محلول قابض لوقف نزيف اللثة (كلوريد الألمنيوم)", "مسدس معجون طبعة السيليكون الإضافي الحجمي (PVS)", "ماوس الماسح الضوئي الرقمي داخل الفم", "قوالب التيجان المؤقتة المصنوعة من الأكريليك", "راتينج تركيب وعجن التاج المؤقت السريع", "لاصق إسمنت الأسنان المؤقت", "أداة لتقشير وإزالة الإسمنت الزائد (Scaler)"),
            prepEn = listOf("Match aesthetic shade using a porcelain shade checklist", "Have appropriate retraction cord size and hemostatic drops ready in a sterile tray", "Mix temporary crown acrylic ingredients, or calibrate the digital intraoral scanner unit"),
            prepAr = listOf("تحديد درجة لون الخزف لتاج المريض المتطابق مع الأسنان المجاورة", "تجهيز مقاسات خيوط إبعاد اللثة المناسبة وقطرات قابض النزيف في صينية نظيفة", "عجن مادة الأكريليك المؤقتة أو تسخين ومعايرة رأس الماسح الضوئي الرقمي"),
            stepsEn = listOf("Hold dynamic retractor controls and water suctions while the dentist shapes the crown structure", "Pass retraction cord packers, and mix heavy and light body PVS materials for physical impressions (or assist during digital scanning)", "Fill the temporary mold with acrylic, seat on prep, peel and trim margins, seal temporary with provisional cement, and scrape away excess cement"),
            stepsAr = listOf("تثبيت مبعد الخد الجانبي وشفاط رذاذ الماء أثناء برد السن وتشكيله من قبل الطبيب", "تمرير أداة كي وخيوط إبعاد اللثة، وخلط معجون الطبعة PVS السائل والثقيل (أو حماية مسار الماسح الرقمي)", "ملء نموذج التاج بالأكريليك، وضبطه في فم المريض، وقص الزوائد، وتثبيته بالإسمنت المؤقت، وإزالة بقايا اللاصق المتيبسة")
        ),

        // 4. Oral Surgery
        Topic(
            id = "surg_simple",
            name = "Simple Extraction",
            section = Section.CLINICAL,
            categoryName = "Oral Surgery",
            overviewEn = "Removal of clinically visible, fully erupted adult teeth using manual hand elevators and dental extraction forceps.",
            overviewAr = "إزالة وخلع الأسنان الظاهرة والبارزة في الفم بالكامل، باستخدام الروافع اليدوية البسيطة وملاقط خلع الأسنان المناسبة لمكان السن.",
            toolsEn = listOf("Sterile local anesthetic syringe kit", "Periosteal elevator (tissue tissue separation)", "Straight elevator (standard 301/34)", "Surgical forceps (dependent on specific tooth numbers)", "Surgical HVE suction tips", "Sterile gauze packs", "Bite block support shell"),
            toolsAr = listOf("أدوات حقن البنج الموضعي المعقمة", "رافع السمحاق لفصل اللفة (Periosteal elevator)", "الروافع المستقيمة المحددة (lever 301 / 34)", "ملاقط الخلع الجراحية المتطابقة مع رقم ومكان السن", "رؤوس شفاط العمليات والدم المعقمة الضيقة", "شاش طبي جراحي معقم مضغوط", "قطعة العض الساندة للفك (Bite block)"),
            prepEn = listOf("Review positive written consent and patient medication history", "Assemble pre-selected sterile surgery forceps and elevators in progressive order", "Load specific anesthetic vials and needles on dental syringes"),
            prepAr = listOf("مراجعة استمارة الموافقة الخطية وتاريخ المريض الدوائي والتحسسي بدقة", "صف وترتيب ملاقط الخلع والروافع الطبية المعقمة ترتيبًا تسلسليًا على الطاولة الجراحية", "تحميل أمبول الحقنة البنج والإبرة المحددة في حقنة طبيب الأسنان المعدنية"),
            stepsEn = listOf("Pass anesthetic syringe quietly below patient's field of view", "Hand periosteal separator, deliver sequential straight elevators, and pass primary extraction forceps", "Use surgical high-vacuum suction to clear bleeding, deliver a folded sterile gauze pad to bite on, and deliver post-extraction guidelines"),
            stepsAr = listOf("تمرير حقنة التخدير بهدوء من تحت ذقن المريض لحمايته من التوتر والخوف", "تقديم رافع السمحاق لفصل الرباط، ثم الروافع المتتالية، وأخيراً ملقط الخلع الفعال للضرس", "استخدام شفاط الجراحة لإبقاء حقل العمل جافًا من الدم، ثم وضع شاش مضغوط ليعض عليه المريض، وتقديم إرشادات ما بعد الخلع")
        ),
        Topic(
            id = "surg_surgical",
            name = "Surgical Extraction",
            section = Section.CLINICAL,
            categoryName = "Oral Surgery",
            overviewEn = "Complex surgical removal of deeply impacted, broken, or multi-rooted teeth, necessitating gum tissue reflection, bone drilling, or tooth sectioning.",
            overviewAr = "خلع جراحي معقد للأسنان والضروس المنطمرة بالكامل بالداخل أو المتكسرة تحت مستوى العظم، ويستدعي فتح شريحة لثوية وحفر جزء من العظم.",
            toolsEn = listOf("Scalpel handle with sterile blade No. 15", "Surgical periosteal elevator", "Surgical handpiece & sterile saline irrigation pump", "Bone bone rongeurs & surgical chisels", "Tooth sectioning burs", "Suture kit (Needle holder, suture thread, tissue scissors)"),
            toolsAr = listOf("مقبض مشرط جراحي مع شفرة معقمة رقم 15", "رافع سمحاق جراحي متين وملاقط الأنسجة", "قبضة حفر جراحية لا تعمل بالهواء ومضخة مياه معقمة (Internal saline)", "ملاقط قضم العظم الجراحية والأزاميل", "سنابل جراحية لتقسيم جذور الضرس المتعددة", "مجموعة أدوات الخياطة (حامل إبرة، خيط معقم، ومقص جراحي الملمس)"),
            prepEn = listOf("Ensure a strictly sterile operatory draping configuration", "Check physical operation of sterile saline irrigation system pump", "Prepare surgical suture threads and mount blade onto the scalpel handle"),
            prepAr = listOf("تهيئة غرفة العمليات بتعقيم جراحي مشدد وتغطية الكرسي بالحواجز المعقمة", "فحص مضخة المياه المعقمة للتأكد من تبريد السنابل الجراحية بالماء المعقم الخالي من الهواء", "تجهيز خيوط الجراحة المعقمة وتركيب شفرة المشرط رقم 15 على مقبضها بأمان"),
            stepsEn = listOf("Transfer loaded scalpel securely, utilize surgical suction continuously, and spray sterile saline sanitizer over active drill zones", "Pass bone removal instruments or root sectioning burs to split molar roots", "Hold surgical retractors, hand suture needle holders, pass tissue scissors, and verify final gauge sponge count"),
            stepsAr = listOf("تمرير المشرط بحذر للجرّاح، وتوجيه الشفاط الجراحي للسرعة، وضخ المصل المعقم عند الحفر لمنع موت العظم", "تقديم ملاقط قضم العظام وسنابل تقسيم جذور الضرس لتسهيل سحبها قطعة تلو الأخرى", "إبعاد شريحة اللثة بالمبعد الطبي، وتمرير حامل إبرة الخياطة الجراحية والمقص، وتسجيل عدد الشاش المستخدم")
        ),
        Topic(
            id = "surg_implants",
            name = "Dental Implants",
            section = Section.CLINICAL,
            categoryName = "Oral Surgery",
            overviewEn = "Aseptic surgical placement of titanium implants into patient jawbone sockets, acting as replacement roots for permanent prosthetic rehabilitation.",
            overviewAr = "غرس جراحي معقم لوتد مصنوع من التيتانيوم النقي داخل عظم فك المريض، ليعمل كجذر اصطناعي داعم للتاج أو الجسر المستقبلي.",
            toolsEn = listOf("Implant surgical console motor", "Sterile implant guide", "Standard drill sequence kit", "Titanium implant fixture pack", "Hand torque wrench kit", "Tissue punch tool", "Cover screw or healing abutment cap", "Sterile disposable surgical drapes"),
            toolsAr = listOf("محرك غرس الأسنان الجراحي والشاشة التابعة له", "دليل الجراحة الجاهز المطبوع (Surgical guide)", "مجموعة سنابل تدريج الغرس (drills sequence)", "وصلة غرس التيتانيوم المعقمة", "مفتاح قياس العزم اليدوي والآلي لشريط الربط", "أداة تثقيب اللثوية الدائرية", "برغي التغطية أو قبعة التشكيل اللثوية (Healing abutment)", "حواجز جراحية كاملة أحادية الاستخدام"),
            prepEn = listOf("Maintain 100% sterile aseptic conditions in the operatory room", "Examine and verify implant motor speed/torque preset values", "Arrange sterile saline bags and drape all unit handles and patient borders"),
            prepAr = listOf("الحفاظ التام على شروط التعقيم الجراحي بنسبة 100% داخل غرفة العيادة", "ضبط وتدقيق إعدادات العزم والسرعة على شاشة جهاز محرك الغرس (implant motor)", "تعليق أكياس المصل المعقم وتغطية جميع مقابض الكرسي والمريض بالشرائح المعقمة وحواجز اللمس"),
            stepsEn = listOf("Hand surgical drills in precise ascending diameter size (lance, pilot, shaping)", "Maintain cool sterile hydration flush lines to preserve living bone tissues", "Transfer sterile implant package carefully to dentist without touching it, pass torque wrench, and provide suture kits"),
            stepsAr = listOf("تقديم سنابل الحفر الجراحي بالترتيب الصاعد (الرمح، التجريبية، والتوسيع النهائي)", "المحافظة على تشغيل تبريد المصل بشكل كفؤ طوال الحفر لحماية الخلايا الحية في العظم", "تقديم علبة زراعة السن المعقمة دون لمسها نهائيًا، ومناولتها للطبيب مع مفتاح العزم، وتجهيز لوازم التخييط")
        ),

        // 5. Orthodontics
        Topic(
            id = "ortho_bonding",
            name = "Orthodontics",
            section = Section.CLINICAL,
            categoryName = "Orthodontics",
            overviewEn = "Direct bonding of orthodontic brackets, placement of archwires, intra-arch bands, and color ligatures to adjust tooth alignment dynamically.",
            overviewAr = "الإجراء التقليدي لتركيب حاصرات وتقويم الأسنان المعدني أو الشفاف، بما في ذلك إلصاق الحاصرات، تمرير الأسلاك، وربط الأربطة الملونة المعدلة.",
            toolsEn = listOf("Orthodontic brackets kit", "Enamel acid-etch gel", "Bracket primer & resin adhesive", "LED curing gun", "Archwire lines", "Distal end cutter (cuts bulk wires)", "Weingart utility pliers", "Mathieu needle forceps (for elastic ties)", "Colored rubber elastomeric O-rings", "Orthodontic scaler & bracket positioner"),
            toolsAr = listOf("علبة حاصرات التقويم المرتبة", "سائل تخريش المينا المناسب", "لاصق ومثبت الحاصرات الخاص (Bond & Resin)", "جهاز مصلب الضوء السلكي المرتفع", "أسلاك التقويم المرنة المعدنية (Archwires)", "قصاصة أسلاك التقويم الحادة (Distal end cutter)", "كماشة التقويم المسطحة (Weingart)", "ملقط Mathieu السريع لتركيب المطاط", "أربطة مطاطية ملونة دائرية (O-rings)", "أداة تقشير التقويم ومحدد موضع الحاصرة الفني"),
            prepEn = listOf("Sterilize orthodontic pliers and position them sequentially on the neat side-tray", "Layout color-coded brackets in exact quadrant arrangements", "Preheat bracket mounting primer bonding liquids"),
            prepAr = listOf("تعقيم وتصفية كماشات ملحقات التقويم وترتيبها بشكل منظم على الطاولة الجانبية", "تنسيق مصفوفة حواصر التقويم الملونة حسب توزيع الأسنان بدقة", "تجهيز السوائل المجففة واللاصق والمصلبات الضوئية"),
            stepsEn = listOf("Set up cheek retractors and maintain bone-dry tooth isolation with suction tips", "Transfer acid-etch gel, rinse, dry, apply tooth bonding primer, and light-cure", "Deliver individual brackets with pre-applied resin glue to the dentist, and light-cure for 20s once properly aligned", "Provide archwires, Weingart pliers, and assist with Mathieu forceps to stretch colorful rubber o-rings active across brackets"),
            stepsAr = listOf("تثبيت مبعدات الشفاه الكبيرة والحفاظ على جفاف تام للأسنان طوال الوقت بواسطة الشفاط", "تمرير جل التخريش، ثم الشطف السريع والتجفيف المتناهي، وتطبيق لاصق البرايمر وتصليبه", "تقديم كل حاصرة مدهونة براتينج اللصق للطبيب وتثبيتها بدقة ثم توجيه الضوء للتصليب 20 ثانية", "تقديم سلك المعدن، ومساعدته في شد الأربطة المطاطية الملونة بالتناوب حول حاصرات الأسنان")
        ),

        // 6. Pediatric Dentistry
        Topic(
            id = "pedo_pulpotomy",
            name = "Pediatric Dentistry",
            section = Section.CLINICAL,
            categoryName = "Pediatric Dentistry",
            overviewEn = "Vital pulp therapy (pulpotomy) and rehabilitation of primary child teeth using preformed protective Stainless Steel Crowns (SSCs).",
            overviewAr = "علاج لب السن الحي للأطفال (الpulpotomy) وترميم وتغطية الأسنان اللبنية الشديدة التضرر باستخدام التيجان المعدنية الجاهزة (Stainless Steel Crowns).",
            toolsEn = listOf("Pediatric diagnostic cassette", "Pediatric dental dams", "Slow-speed handpiece with round burs", "Formocresol or Mineral Trioxide Aggregate (MTA)", "Zinc Oxide Eugenol (ZOE) base paste", "Preformed Stainless Steel Crowns (SSC kit)", "Crown contouring pliers (crimping pliers)", "Glass Ionomer luting cement", "Kid-friendly reward capsules"),
            toolsAr = listOf("علبة أدوات الفحص المخصصة للأطفال", "عوازل مطاطية ملونة صغيرة للأطفال", "سنابل دائرية بطيئة ومحرك بطيء", "دواء فورمو كريزول أو مادة MTA لترميم العصب", "معجون قاعدة أكسيد الزنك والأوجينول (ZOE)", "طقم التيجان المعدنية الجاهزة للأطفال (SSC)", "كماشة ثني وتكييف حواف تيجان الأطفال", "إسمنت غلاس أيونومر للإلصاق الدائم", "كبسولات هدايا تشجيعية للأطفال"),
            prepEn = listOf("Lay out pediatric dental dam sheets and tiny clamp sizes", "Ready MTA or formocresol pulp medicaments in clean wells", "Assemble a customized assortment of stainless steel crowns for pre-trial sizing tests"),
            prepAr = listOf("تجهيز شرائح المطاط الصغيرة وملاقط وعوازل اللعاب للأطفال بمقاساتها الصغيرة", "خلط مادة عصب الأطفال MTA أو مادة الفورمو كريزول في وعاء معقم ونظيف", "ترتيب مجموعة متدرجة المقاسات من التيجان المعدنية لتجربتها على ضروس الطفل"),
            stepsEn = listOf("Leverage comforting kid-friendly descriptions (e.g. 'tooth raincoat' for rubber dams)", "Provide slow-speed handpiece to debride decay; mix and deliver pulp healing medications to cavity floor", "Mount candidate steel crowns onto dental holder instruments, pass contouring pliers to crimp edges", "Mix chemical glass ionomer cement, fill the crown, and guide children to bite hard on cotton rolls to secure fit"),
            stepsAr = listOf("استخدام تعبيرات تجميلية تناسب الطفل (مثل 'معطف المطر للسن' للتعبير عن العازل المطاطي)", "تقديم قبضة الحفر البطيئة لتنظيف التسوس، ثم خلط وتقديم مادة علاج العصب (MTA) لقاع الفتحة", "تقديم التيجان المرشحة للمقاس، ومناولة كماشة ثني الحواف للطبيب لتعديل العنق وتقفيل المينا بجودة اللثة", "خلط إسمنت الغلاس أيونومر السريع، ملء السن وتوجيه الطفل للعض بقوة على رول قطن لإتمام الالتصاق")
        ),

        // 7. Periodontics
        Topic(
            id = "perio_srp",
            name = "Periodontics",
            section = Section.CLINICAL,
            categoryName = "Periodontics",
            overviewEn = "Therapy targeting deep periodontal pockets: non-surgical subgingival scaling and root planing (SRP) utilizing ultrasonic cavitrons and hand curettes.",
            overviewAr = "علاجات اللثة والأنسجة المحيطة بالأسنان وتضم التقليح وإزالة الرواسب الجيرية العميقة من تحت اللثة بالـ ultrasonic والمجارف اليدوية الخاصة.",
            toolsEn = listOf("Ultrasonic scaler device", "Sterile scaler tip inserts", "Gracey hand curettes (1/2, 11/12, 13/14 set)", "Periodontal pocket depth probe", "Antimicrobial irrigation syringes (Chlorhexidine)", "High-airflow saliva ejectors"),
            toolsAr = listOf("جهاز تنظيف الجير فوق وتحت اللثوي (Ultrasonic scaler)", "مسامير ورؤوس جهاز التقليح المعقمة", "مجارف غريسي اليدوية الكاملة (Gracey curettes 1/2, 11/12, 13/14)", "مجس قياس جيوب اللثة المليمترية (Periodontal probe)", "سرنقة غسيل الجيوب بمحلول الكلورهيكسيدين المعقم", "خراطيم سحب اللعاب والرذاذ فائقة السحب"),
            prepEn = listOf("Test specific water flow operations within the ultrasonic instrument", "Arrange the system of Gracey curettes orderly by their working areas (anterior/posterior margins)", "Draw chlorhexidine clean irrigant inside irrigation syringe packages"),
            prepAr = listOf("فحص تدفق رذاذ الماء البارد المبرد لرأس جهاز تنظيف الجير بالموجات", "تصفية مجارف Gracey اليدوية وفقًا لمناطق الأسنان الموزعة لها (أمامية/ خلفية)", "تعبئة سائل الغسيل الكلورهيكسيدين في سرنجة شطف اللثة المزودة بإبرة عمياء"),
            stepsEn = listOf("Provide the millimetric periodontal probe first and note down depths in pocket files on screen", "Hold constant wide-angle high-airflow suction to capture fine heavy aerosol clouds during plaque scaling", "Provide correct Gracey hand curettes for micro-scraping root facades, and flush the treated sulcus with chlorhexidine solution"),
            stepsAr = listOf("تقديم مجس اللثة المدرج أولاً وكتابة أرقام وعمق الجيوب اللثوية على نظام العيادة مباشرة", "توجيه الشفاط عالي السعة لسحب رذاذ الماء الكثيف والدم ومختلف الميكروبات المتطايرة", "تقديم مجارف Gracey المطابقة للمنطقة للمساعدة في كشط الجير الملتصق بالجذر، ثم شل الجيب لتعقيمه بالكلورهيكسيدين")
        ),

        // === SECTION 3: DENTAL TOOLKIT ===
        // 1. Dental Devices
        Topic(
            id = "tool_autoclave",
            name = "Autoclave",
            section = Section.TOOLKIT,
            categoryName = "Dental Devices",
            overviewEn = "Class-B steam sterilizer generating saturated hot steam under pressures to sterilize all high-load clinical instruments completely.",
            overviewAr = "جهاز التعقيم البخاري من الفئة B (Class-B Autoclave) الذي يعمل على توليد بخار مشبع تحت ضغط مرتفع لقتل الميكروبات تمامًا على الأدوات.",
            toolsEn = listOf("Autoclave machine", "Chemical indicators", "Spore test vials", "Distilled water tanks", "Sterile printing logs"),
            toolsAr = listOf("جهاز الأوتوكلاف الحديث", "أشرطة المؤشرات الكيميائية للحرارة", "قوارير اختبار جراثيم السبور الشهرية", "خزانات المياه المقطرة النقية", "سجلات توثيق الطباعة والحرارة والضغط"),
            prepEn = listOf("Examine status of clean distilled water level", "Inspect door safety seal rings and exhaust filtration components", "Update sterilization notebook record logs daily"),
            prepAr = listOf("التأكد من ملء خزان المياه المقطرة النظيفة الخالية من المعادن", "فحص إطار الباب المطاطي لضمان كتم الضغط وفلتر العادم الداخلي", "تحديث سجل التوثيق اليومي للتعقيم ونشره ورقياً ورقابة الدورة"),
            stepsEn = listOf("Pack dirty surgical instruments cleanly and seal properly inside protective sterilization wrappers", "Load packages inside modern metal trays avoiding any close overlapping", "Set dynamic cycle to 134°C for 3-5 minutes under pressure; verify physical indicator color transformations before storage"),
            stepsAr = listOf("تعبئة الأدوات الجافة المعقمة مبدئيًا داخل أظرف التعقيم الورقية والبلاستيكية وكبسها", "ترتيب الحزم بانتظام على الرفوف المعدنية الداخلية دون تكديس يعيق البخار", "تسهيل دورة 134 درجة مئوية تحت الضغط؛ وفحص تحول ألوان شريط التعقيم على المغلف قبل الحفظ")
        ),
        Topic(
            id = "tool_scanner",
            name = "Digital Intraoral Scanner",
            section = Section.TOOLKIT,
            categoryName = "Dental Devices",
            overviewEn = "Modern non-contact 3D digital imaging wand captured details of patient crowns and gingival margins dynamically without standard paste impressions.",
            overviewAr = "كاميرا مسح ضوئي مجسم رقمي داخل الفم (Intraoral Scanner) لالتقاط هياكل الأسنان واللثة بدقة عالية وتجنب القياس اليدوي بالمعجون.",
            toolsEn = listOf("Intraoral scan head tip", "Digital scanner base engine", "High-speed computer console link", "Sensor barrier sleeve wrapping"),
            toolsAr = listOf("رأس كاميرا المسح الضوئي (scanner tip)", "جهاز المسح الضوئي المركزي وشاشة العرض", "وصلة كمبيوتر مدمجة سريعة البرمجة", "غلاف الحماية الشفاف المانع لتلوث الرأس"),
            prepEn = listOf("Autoclave or chemical sanitize the removable scanner tip", "Boot up CAD-CAM imaging system software and create patient records file", "Check target accuracy calibration metrics of the optical lens head"),
            prepAr = listOf("تعقيم رأس الماسح الضوئي القابل للفصل عبر الأوتوكلاف أو المطهر البارد المعتمد", "تشغيل برنامج كاد كام (CAD-CAM) الطبي وفتح ملف المريض للتسجيل", "التأكد من كفاءة معايرة دقة العدسات الطيفية الضوئية"),
            stepsEn = listOf("Affix sterilized tip, drag sensor barrier, and hand scanning wand to dentist", "Ensure full continuous suction of patient saliva to prevent optical distortion during capturing", "Verify 3D digital model boundary margins on the monitor screen prior to exporting data directly to laboratory"),
            stepsAr = listOf("تركيب الرأس المعقم، سحب حزام العزل، وتسليم قبضة الماسح الضوئي للطبيب", "الحفاظ على جفاف الفم بالكامل بالشفاط لضمان عدم حدوث انكسار للضوء أو خطأ في الطبعة الرقمية", "تدقيق الطبعة الرقمية ثلاثية الأبعاد على الشاشة ومراجعة حواف البرد قبل إرسال الملف لمختبر الأسنان")
        ),

        // 2. Small Dental Tools & Accessories
        Topic(
            id = "tool_burs",
            name = "Dental Burs",
            section = Section.TOOLKIT,
            categoryName = "Small Dental Tools & Accessories",
            overviewEn = "Precision rotary drills fabricated in carbon carbide or natural diamond grit, grouped by form and surgical utility for restructuring of tooth enamel.",
            overviewAr = "أدوات وسنابل الحفر والبرد الدوارة الدقيقة (Dental Burs) المصنوعة من الكاربايد الحاد أو حبيبات الألماس، وتصنف حسب شكلها ووظيفتها.",
            toolsEn = listOf("Round burs (decay entry)", "Pear-shaped burs (cavity formulation)", "Fissure burs (defining walls)", "Inverted cone burs (mechanical locks)", "Fine diamond tapered burs (crown prep finishing)", "Air-water handpiece adapters"),
            toolsAr = listOf("السنابل الدائرية (لإزالة تسوس العاج)", "السنابل كمثرية الشكل (pear-shaped للحجر)", "سنابل الشق الاسطوانية (fissure burs للعلب)", "سنابل المخروط المعكوس (Inverted cone)", "سنابل الألماس المخروطية الناعمة (لإنهاء برد التاج)", "محولات قبضات الهواء والماء الدوارة"),
            prepEn = listOf("Organize all burs by shape, length, and coarse-fine grit ratings in a systemic bur holder block", "Check each bur shank head for wear or rust, and replace them instantly if dull", "Place diagnostic dental mirrors ready beside bur kits"),
            prepAr = listOf("ترتيب وتنظيم السنابل في صينية مخصصة حسب الشكل ودرجة الخشونة", "فحص ساق كل سنبلة للتأكد من خلوه من الانحناء أو الصدأ واستبدال السنابل التالفة فورًا", "توفير مرآة فحص الأسنان بجانب علبة السنابل دائمًا"),
            stepsEn = listOf("Help clinician select round or pear-shaped burs for inicial cavity access, or diamond tapered burs for crown preparations", "Mount the appropriate bur into the high-speed chuck securely; pull-test for absolute safety locking", "Suction water spray efficiently to keep visibility high during drilling and cool the tooth pulp"),
            stepsAr = listOf("مساعدة الطبيب في اختيار السنابل الدائرية أو الكمثرية للوصول الأولي لتسوس الأسنان، أو سنابل الألماس لبرد التيجان", "تركيب السنبلة المحددة في قبضة التوربين وسحبها برفق يدويًا للتأكد من إحكام قفلها تمامًا والضمان", "شفط المياه بكفاءة عالية لتبريد عصب السن والحفاظ على وضوح الروية أثناء استخدام السنابل")
        ),
        Topic(
            id = "tool_matrices",
            name = "Matrix Systems",
            section = Section.TOOLKIT,
            categoryName = "Small Dental Tools & Accessories",
            overviewEn = "Mechanical containment designs (Tofflemire band, sectional matrices, Garrison/Palodent systems) employed to build missing tooth walls temporarily during fillings placement.",
            overviewAr = "أنظمة المصفوفات الميكانيكية الداعمة (أطواق Tofflemire والمصفوفات المقطعية Garrison/Palodent) المستخدمة لبناء الجدران وبناء الفواصل المفقودة مؤقتًا.",
            toolsEn = listOf("Tofflemire matrix retainer band", "Ultra-thin stainless sectional bands", "Contact tension rings/clamps", "Matrix placement forceps", "Contoured anatomical matrix sheets"),
            toolsAr = listOf("طوق مصفوفة توفليماير الفولاذي المعدني", "مصفوفات مقطعية رقيقة جدًا من الفولاذ (sectional bands)", "حلقات الضغط المعدنية وبراغي التوتر", "ملقط تركيب وشد طوق المصفوفات", "شرائح وتيجان معدنية مشكلة تشريحيًا"),
            prepEn = listOf("Ready multiple contour matrix leaf shapes and matching retention clamp rings", "Clean the Tofflemire guide channel slots and grease joints", "Ready wedge tools to secure the bottom matrix margins"),
            prepAr = listOf("ترتيب رقائق الطوق المعدني المقطر بمختلف الأطوال وملائمة حلقات الشد والضغط للموعد", "تنظيف قفل ومفاصل طوق Tofflemire وتطهيرها لتسهيل الدوران", "صف أوتاد الخشب الضرورية لإغلاق حواف المصفوفة السفلية ومنع تسرب الحشوة"),
            stepsEn = listOf("Pass the loaded Tofflemire matrix loop or specialized sectional contact system carefully", "Assist the dentist in verifying that the lower boundary of the matrix is tightly sealed subgingivally", "Hand wedges and matrix contouring hand tools to shape a natural contact surface"),
            stepsAr = listOf("تمرير طوق مصفوفة Tofflemire المجهز أو المنظومة المقطعية للجدران الجانبية ليد الطبيب", "مساعدة الطبيب في التأكد من تلاقي حافة المصفوفة السفلى مع السن المكسور تحت مستوى اللثة لمنع التسريب", "تقديم أوتاد الغلق وأدوات تعديل انحناء الحشوات للحصول على تلامس طبيعي بين الأسنان")
        )
    )
}
