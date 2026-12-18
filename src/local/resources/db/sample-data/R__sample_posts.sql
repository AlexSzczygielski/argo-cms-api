TRUNCATE posts, users RESTART IDENTITY;

INSERT INTO users (email, first_name, last_name)
VALUES ('stanislaw.staszic@example.com', 'Stanisław', 'Staszic'),
       ('napoleon.bonaparte@example.com', 'Napoleon', 'Bonaparte'),
       ('karol.borchardt@example.com', 'Karol', 'Borchardt');

INSERT INTO posts (author_id, title, summary, content, status, published_at)
VALUES ((SELECT id FROM users WHERE email = 'stanislaw.staszic@example.com'),
        'Regaty o Złote Runo - Ogólnopolski Puchar Żeglarski AGH',
        'Załoga SKR ARGO AGH Kraków sięga po Złote Runo na Jeziorze Rożnowskim!',
        'Majowy weekend zabrał nas dalej niż zwykle - Regaty o Złote Runo rozegrane na wodach Morza Egejskiego u wybrzeży Grecji okazały się niezapomnianym przeżyciem. Silny meltemi, krystalicznie czysta woda i widok wysp na horyzoncie towarzyszyły nam przez cały czas rywalizacji.

Nasza załoga od pierwszego wyścigu odnalazła się świetnie w wymagających warunkach śródziemnomorskich, skutecznie wykorzystując każdą zmianę wiatru i konsekwentnie punktując w czołówce. Finał nie pozostawiał złudzeń — pierwsze miejsce i złoty puchar dla SKR ARGO AGH Kraków.

Dziękujemy organizatorom za wzorowo przygotowane zawody i do zobaczenia za rok!',
        'PUBLISHED',
        '2026-06-10 12:00:00 Europe/Warsaw'),

       ((SELECT id FROM users WHERE email = 'napoleon.bonaparte@example.com'),
        'Puchar Kolchidy 2024',
        'Trzy nasze załogi wystartowały w Pucharze Kolchidy.',
        'Puchar Kolchidy był dla nas prawdziwym sprawdzianem. W ciągu trzech dni wiatr zmieniał się od ledwie wyczuwalnej bryzy po porywy, przy których trzeba było walczyć o każdy metr.

Nie obyło się bez falstartów, ale wszystkie trzy załogi ukończyły komplet wyścigów. Wracamy z cennym doświadczeniem i planem na przyszły sezon.',
        'PUBLISHED',
        '2024-05-26 12:00:00 Europe/Warsaw'),

       ((SELECT id FROM users WHERE email = 'karol.borchardt@example.com'),
        'Wiosenne porządki w przystani',
        'Przed sezonem przygotowujemy łodzie do pływania.',
        'Zanim wypłyniemy, łodzie muszą być gotowe. W weekend myliśmy kadłuby, sprawdzaliśmy olinowanie i naprawialiśmy drobne usterki. Czysta łódź płynie szybciej, a sprawny sprzęt to bezpieczniejsze pływanie.',
        'PUBLISHED',
        '2026-03-20 12:00:00 Europe/Warsaw'),

       ((SELECT id FROM users WHERE email = 'karol.borchardt@example.com'),
        'Pierwsze treningi na wodzie',
        'Zaczynamy przygotowania do sezonu regatowego.',
        'Wraz z cieplejszymi dniami wracamy na wodę. Na treningach ćwiczymy zwroty, starty i manewry przy boi, a na koniec każdego spotkania rozgrywamy krótkie wyścigi treningowe.',
        'DRAFT',
        NULL),

       ((SELECT id FROM users WHERE email = 'karol.borchardt@example.com'),
        'Przeprawa przez Symplegady',
        'Najtrudniejszy odcinek naszego jesiennego rejsu.',
        'Symplegady, czyli zderzające się skały, od zawsze straszyły żeglarzy. Przepłynęliśmy między nimi o świcie, przy słabym wietrze i dużej fali.

Pomogła dobra komunikacja na pokładzie i spokojny sternik. Wszyscy wrócili cali, a łódź tylko lekko podrapana.',
        'PENDING',
        NULL);
