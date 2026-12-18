(function (window) {
  const STORAGE_KEY = 'java_interaktif_puanlar_v1';

  const CURRICULUM = [
    {
      module: '0_giris',
      title: '0. Java\'ya Giriş ve Temel Kavramlar',
      topics: [
        { id: '0_1', folder: '1_java_giris', title: '1. Java Giriş (print / println)' },
        { id: '0_2', folder: '2_linux', title: '2. Linux Terminal Temelleri' },
        { id: '0_3', folder: '3_degisken', title: '3. Değişkenler ve Veri Tipleri' },
        { id: '0_4', folder: '4_sabitler', title: '4. Sabitler (final) ve Kaçış Karakterleri' },
        { id: '0_5', folder: '5_operatörler', title: '5. Operatörler ve İşlem Önceliği' },
        { id: '0_6', folder: '6_string', title: '6. String Metotları ve Karşılaştırma' }
      ]
    },
    {
      module: '1_koşul ve döngü',
      title: '1. Koşul ve Döngü Yapıları',
      topics: [
        { id: '1_1', folder: '1_if-else', title: '1. if - else if - else Yapısı' },
        { id: '1_2', folder: '2_switch-case', title: '2. switch - case ve break' },
        { id: '1_3', folder: '3_for', title: '3. for Döngüsü Laboratuvarı' },
        { id: '1_4', folder: '4_while', title: '4. while Döngüsü Laboratuvarı' },
        { id: '1_5', folder: '5_do-while', title: '5. do - while Döngüsü' }
      ]
    },
    {
      module: '2_diziler',
      title: '2. Diziler ve Dizi Algoritmaları',
      topics: [
        { id: '2_1', folder: '1_dizi giriş', title: '1. 1D Dizilere Giriş ve İstatistik' },
        { id: '2_2', folder: '2_string dizi', title: '2. String Dizileri (split / join)' },
        { id: '2_3', folder: '3_2D diziler', title: '3. İki Boyutlu (2D) Diziler ve Matrisler' },
        { id: '2_4', folder: '4_dizi algoritma', title: '4. Dizi Sıralama ve Arama Algoritmaları' }
      ]
    },
    {
      module: '3_fonksiyonlar',
      title: '3. Fonksiyonlar (Metotlar)',
      topics: [
        { id: '3_1', folder: '1_fonksiyon-giriş', title: '1. Metot Tanımı, Overloading & Pass-by-Value' },
        { id: '3_2', folder: '2_fonksiyon return', title: '2. return Deyimi ve Değer Döndürme' },
        { id: '3_3', folder: '3_fonksiyonlar ve diziler', title: '3. Metotlara Dizi Gönderme ve Döndürme' },
        { id: '3_4', folder: '4_rekürsif fonksiyonlar', title: '4. Rekürsif (Özyinelemeli) Fonksiyonlar' }
      ]
    },
    {
      module: '4_dosyalar',
      title: '4. Dosya İşlemleri (I/O)',
      topics: [
        { id: '4_1', folder: '1_dosya oku-yaz', title: '1. Dosya Okuma ve Yazma (append/overwrite)' },
        { id: '4_2', folder: '2_rasgele erişimli dosyalar', title: '2. Rastgele Erişimli Dosyalar (seek)' }
      ]
    },
    {
      module: '5_class',
      title: '5. Nesne Yönelimli Programlama (OOP)',
      topics: [
        { id: '5_1', folder: '1_class-tanım', title: '1. Sınıf (Class) ve Nesne (Object)' },
        { id: '5_2', folder: '2_class-constructor', title: '2. Kurucu Metotlar (Constructor)' },
        { id: '5_3', folder: '3_static-class', title: '3. static Üyeler ve Metotlar' },
        { id: '5_4', folder: '4_kapsulleme', title: '4. Kapsülleme (Encapsulation)' },
        { id: '5_5', folder: '5_class_ve_fonksiyonlar', title: '5. Nesnelerin Metotlara Aktarılması' },
        { id: '5_6', folder: '6_class_ve_diziler', title: '6. Nesne Dizileri' },
        { id: '5_7', folder: '7_composition', title: '7. Composition (HAS-A İlişkisi)' },
        { id: '5_8', folder: '8_kalıtım', title: '8. Kalıtım (Inheritance / IS-A)' },
        { id: '5_9', folder: '9_polymorphizm', title: '9. Çok Biçimlilik (Polymorphism)' },
        { id: '5_A', folder: 'A_soyut-sınıflar', title: 'A. Soyut Sınıflar (Abstract Class)' },
        { id: '5_B', folder: 'B_arayüzler', title: 'B. Arayüzler (Interface)' }
      ]
    },
    {
      module: '6_koleksiyonlar',
      title: '6. Java Koleksiyonları (Collections)',
      topics: [
        { id: '6_1', folder: '1_generics_ve_koleksiyonlar_giris', title: '1. Generics ve Autoboxing' },
        { id: '6_2', folder: '2_list_arayuzu_ve_siniflari', title: '2. List (ArrayList & LinkedList)' },
        { id: '6_3', folder: '3_set_ve_kumeler', title: '3. Set ve Küme İşlemleri' },
        { id: '6_4', folder: '4_queue_ve_kuyruklar', title: '4. Queue, Deque ve PriorityQueue' },
        { id: '6_5', folder: '5_map_ve_anahtar_deger', title: '5. Map (HashMap & TreeMap)' },
        { id: '6_6', folder: '6_iterator_ve_siralama_araclari', title: '6. Iterator, Comparable & Collections' }
      ]
    },
    {
      module: '7_paketler',
      title: '7. Paketler ve Modül Sistemi (JPMS)',
      topics: [
        { id: '7_1', folder: '1_paketler_ve_import', title: '1. Paketler, import ve Erişim Belirleyiciler' },
        { id: '7_2', folder: '2_modul_sistemi_jpms', title: '2. Java 9 Modül Sistemi (JPMS)' }
      ]
    },
    {
      module: '8_ileri konular',
      title: '8. İleri Seviye Java Konuları',
      topics: [
        { id: '8_1', folder: '1_istisna_yonetimi', title: '1. İstisna Yönetimi (try-catch-finally)' },
        { id: '8_2', folder: '2_hazir_siniflar_ve_tarih_saat', title: '2. Hazır Sınıflar, BigDecimal & java.time' },
        { id: '8_3', folder: '3_lambda_ve_stream_api', title: '3. Lambda İfadeleri ve Stream API' },
        { id: '8_4', folder: '4_multithreading_ve_es_zamanlilik', title: '4. Multithreading ve synchronized' },
        { id: '8_5', folder: '5_jdbc_ve_veritabani', title: '5. JDBC, PreparedStatement & Transaction' },
        { id: '8_6', folder: '6_birim_testleri_junit5', title: '6. Birim Testleri (JUnit 5)' }
      ]
    }
  ];

  function loadAllScores() {
    try {
      const raw = localStorage.getItem(STORAGE_KEY);
      return raw ? JSON.parse(raw) : {};
    } catch (e) {
      return {};
    }
  }

  function saveScore(topicId, score) {
    try {
      const all = loadAllScores();
      all[topicId] = Math.max(all[topicId] || 0, score);
      localStorage.setItem(STORAGE_KEY, JSON.stringify(all));
    } catch (e) {
      // file:// veya gizli sekme kısıtı varsa sessizce geç
    }
  }

  function getScore(topicId) {
    const all = loadAllScores();
    return typeof all[topicId] === 'number' ? all[topicId] : null;
  }

  function resetAllScores() {
    try {
      localStorage.removeItem(STORAGE_KEY);
    } catch (e) {}
  }

  function escapeHtml(str) {
    return String(str)
      .replace(/&/g, '&amp;')
      .replace(/</g, '&lt;')
      .replace(/>/g, '&gt;');
  }

  function highlightJava(code) {
    const tokens = [];
    let s = escapeHtml(code);
    const save = (cls, text) => {
      const idx = tokens.length;
      tokens.push(`<span class="${cls}">${text}</span>`);
      return `@@TOK_${idx}@@`;
    };
    // Comments
    s = s.replace(/(\/\/[^\n]*|\/\*[\s\S]*?\*\/)/g, m => save('hl-cmt', m));
    // Strings & chars
    s = s.replace(/(&quot;|")([^"\n\\]|\\.)*(&quot;|")/g, m => save('hl-str', m));
    s = s.replace(/'([^'\n\\]|\\.)*'/g, m => save('hl-str', m));
    // Keywords
    s = s.replace(/\b(public|private|protected|class|interface|abstract|extends|implements|static|final|void|return|if|else|switch|case|default|break|continue|for|while|do|new|this|super|try|catch|finally|throw|throws|import|package|module|requires|exports|opens|transitive|synchronized|volatile|true|false|null)\b/g,
      m => save('hl-kw', m));
    // Types
    s = s.replace(/\b(int|double|float|long|short|byte|char|boolean|String|System|Math|Arrays|Scanner|ArrayList|LinkedList|HashSet|TreeSet|HashMap|TreeMap|Queue|PriorityQueue|ArrayDeque|List|Set|Map|Iterator|Collections|Optional|BigDecimal|LocalDate|LocalTime|LocalDateTime|Stream|Collectors|Thread|Runnable|ExecutorService|Connection|PreparedStatement|Statement|ResultSet|Exception|RuntimeException|ArithmeticException|NullPointerException|ArrayIndexOutOfBoundsException|FileWriter|BufferedReader|RandomAccessFile)\b/g,
      m => save('hl-type', m));
    // Numbers
    s = s.replace(/\b(\d+(\.\d+)?[fFdDlL]?)\b/g, m => save('hl-num', m));
    // Restore tokens
    s = s.replace(/@@TOK_(\d+)@@/g, (_, i) => tokens[Number(i)]);
    return s;
  }

  function setCode(id, code) {
    const el = document.getElementById(id);
    if (el) el.innerHTML = highlightJava(code);
  }

  function consoleClear(id) {
    const el = document.getElementById(id);
    if (el) el.innerHTML = '';
  }

  function consoleLog(id, text, type = 'out') {
    const el = document.getElementById(id);
    if (!el) return;
    const div = document.createElement('div');
    div.className = `console-line ${type}`;
    div.textContent = text;
    el.appendChild(div);
  }

  function getFlatTopics() {
    const flat = [];
    for (const m of CURRICULUM) {
      for (const t of m.topics) {
        flat.push({
          ...t,
          module: m.module,
          moduleTitle: m.title,
          relPath: `${encodeURIComponent(m.module)}/${encodeURIComponent(t.folder)}/index.html`
        });
      }
    }
    return flat;
  }

  function initTopbar(topicId, pageTitle) {
    const flat = getFlatTopics();
    const idx = flat.findIndex(t => t.id === topicId);
    const prev = idx > 0 ? flat[idx - 1] : null;
    const next = idx >= 0 && idx < flat.length - 1 ? flat[idx + 1] : null;
    const saved = getScore(topicId);

    const navHtml = `
      <div class="topbar-left">
        <a href="../../index.html">🏠 Ana Portal</a>
        <span class="topbar-title">${escapeHtml(pageTitle)}</span>
      </div>
      <div class="topbar-right">
        ${prev ? `<a href="../../${prev.relPath}">⬅️ Önceki</a>` : ''}
        ${next ? `<a href="../../${next.relPath}">Sonraki ➡️</a>` : ''}
        <span class="score-pill" id="topbar-score">Puan: ${saved !== null ? saved : 0} / 100</span>
      </div>
    `;
    const bar = document.getElementById('topbar');
    if (bar) bar.innerHTML = navHtml;
  }

  function normalizeText(v) {
    return String(v || '').trim().replace(/\s+/g, ' ').toLowerCase();
  }

  function initQuiz(containerId, topicId, questions) {
    const root = document.getElementById(containerId);
    if (!root) return;

    const pointsPerQ = Math.round(100 / questions.length);

    let html = `
      <div class="quiz-header">
        <h2>📝 Pekiştirme Alıştırmaları (${questions.length} Soru)</h2>
        <span class="badge">Her soru ~${pointsPerQ} puan</span>
      </div>
    `;

    questions.forEach((q, idx) => {
      html += `<div class="quiz-card" id="qcard-${idx}">`;
      html += `<div class="quiz-q">${idx + 1}. ${escapeHtml(q.question)}</div>`;
      if (q.code) {
        html += `<div class="quiz-code">${highlightJava(q.code)}</div>`;
      }
      if (q.type === 'mcq') {
        html += `<div class="quiz-options">`;
        q.options.forEach((opt, oi) => {
          html += `
            <label class="quiz-opt">
              <input type="radio" name="q_${idx}" value="${oi}">
              <span>${escapeHtml(opt)}</span>
            </label>
          `;
        });
        html += `</div>`;
      } else {
        const placeholder = q.placeholder || 'Cevabınızı buraya yazın...';
        html += `<input type="text" id="qinput-${idx}" placeholder="${escapeHtml(placeholder)}" autocomplete="off">`;
      }
      html += `<div class="quiz-feedback" id="qfb-${idx}"></div>`;
      html += `</div>`;
    });

    html += `
      <div class="btn-row">
        <button class="btn btn-success" id="quiz-check-btn">✅ Cevapları Kontrol Et ve Puanla</button>
        <button class="btn btn-secondary" id="quiz-reset-btn">🔄 Alıştırmaları Sıfırla</button>
      </div>
      <div class="quiz-summary" id="quiz-summary"></div>
    `;

    root.innerHTML = html;

    document.getElementById('quiz-check-btn').addEventListener('click', () => {
      let correctCount = 0;
      questions.forEach((q, idx) => {
        const card = document.getElementById(`qcard-${idx}`);
        const fb = document.getElementById(`qfb-${idx}`);
        let isCorrect = false;
        let answered = false;

        if (q.type === 'mcq') {
          const checked = root.querySelector(`input[name="q_${idx}"]:checked`);
          if (checked) {
            answered = true;
            isCorrect = Number(checked.value) === q.answer;
          }
        } else {
          const val = document.getElementById(`qinput-${idx}`).value;
          if (val.trim() !== '') {
            answered = true;
            const accepted = Array.isArray(q.answer) ? q.answer : [q.answer];
            const normVal = normalizeText(val);
            isCorrect = accepted.some(a => normalizeText(a) === normVal);
          }
        }

        card.classList.remove('correct', 'wrong');
        fb.classList.remove('ok', 'err');
        fb.classList.add('show');

        if (isCorrect) {
          correctCount++;
          card.classList.add('correct');
          fb.classList.add('ok');
          fb.innerHTML = `✅ <strong>Doğru!</strong> ${escapeHtml(q.explanation || '')}`;
        } else {
          card.classList.add('wrong');
          fb.classList.add('err');
          const correctText = q.type === 'mcq'
            ? q.options[q.answer]
            : (Array.isArray(q.answer) ? q.answer[0] : q.answer);
          fb.innerHTML = `${answered ? '❌ <strong>Yanlış.</strong>' : '⚠️ <strong>Boş bırakıldı.</strong>'} Doğru cevap: <code>${escapeHtml(correctText)}</code>. ${escapeHtml(q.explanation || '')}`;
        }
      });

      const score = Math.round((correctCount / questions.length) * 100);
      saveScore(topicId, score);

      const pill = document.getElementById('topbar-score');
      if (pill) pill.textContent = `Puan: ${score} / 100`;

      const summary = document.getElementById('quiz-summary');
      summary.classList.add('show');
      summary.innerHTML = `🏆 Sonuç: ${questions.length} sorudan ${correctCount} doğru — Toplam Puanınız: ${score} / 100 ${score === 100 ? '🎉 Mükemmel!' : score >= 70 ? '👍 Çok iyi!' : '💡 Yukarıdaki laboratuvarda deneyerek tekrar deneyebilirsiniz.'}`;
    });

    document.getElementById('quiz-reset-btn').addEventListener('click', () => {
      questions.forEach((q, idx) => {
        const card = document.getElementById(`qcard-${idx}`);
        const fb = document.getElementById(`qfb-${idx}`);
        card.classList.remove('correct', 'wrong');
        fb.classList.remove('show', 'ok', 'err');
        if (q.type === 'mcq') {
          root.querySelectorAll(`input[name="q_${idx}"]`).forEach(r => r.checked = false);
        } else {
          document.getElementById(`qinput-${idx}`).value = '';
        }
      });
      const summary = document.getElementById('quiz-summary');
      summary.classList.remove('show');
    });
  }

  window.JavaApp = {
    CURRICULUM,
    escapeHtml,
    highlightJava,
    setCode,
    consoleClear,
    consoleLog,
    saveScore,
    getScore,
    loadAllScores,
    resetAllScores,
    initTopbar,
    initQuiz
  };
})(window);
