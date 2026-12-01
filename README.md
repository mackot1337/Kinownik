# Kinownik

## Makiety, ekrany, mapa nawigacji

Link Figma: https://www.figma.com/design/kbXAX3noWoRDkma3G7pkQp/Kinownik?t=SoGHguWWdYFxrV5I-0

## Opis aplikacji i funkcjonalności

### 1. Wstęp

Na zaliczenie z aplikacji mobilnych przygotowuję aplikację na system Android o nazwie Kinownik. Służy do zapisywania filmów i seriali: tego, co chcę obejrzeć, i tego, co już obejrzałem. Oferuje łączenie z darmową filmową bazą danych do wyszukiwania.
### 2. Cel projektu

Celem jest aplikacja, z której da się korzystać na co dzień. Po otwarciu mam widzieć, co mam zapisane na później, i móc szybko dostać pomysł na wieczór. Po seansie chcę dopisać datę i wystawić ocenę.

### 3. Założenia

Projekt robię sam, na telefon z Androidem, z interfejsem po polsku. Zakładam jednego użytkownika, bez zakładania konta i bez własnego serwera.

Lista do obejrzenia, biblioteka, oceny, seanse, zdjęcia i miejsca są zapisane lokalnie. Internet jest potrzebny przy podpowiedziach na wieczór i przy wyszukiwaniu tytułu w bazie. Po dodaniu tytułu jego nazwa, opis i plakat zostają u mnie, więc bibliotekę da się otworzyć także bez sieci.

### 4. Zakres

W aplikacji jest sześć ekranów: do obejrzenia, na wieczór, biblioteka, szukanie w bazie, tytuł i nowy seans.

Na ekranie tytułu da się odtworzyć zwiastun z TMDb + youtube w aplikacji i ścieżkę dźwiękową prawdopodobnie spotify api po artyście. Propozycje na wieczór pojawiają się z animacją.

Apliakcja obsługuje geolokalizację

### 5. Funkcjonalności

Po uruchomieniu widzę ekran „Do obejrzenia”. Karta „Na wieczór” prowadzi przez cztery pytania do sześciu propozycji. Na liście pod spodem każdy tytuł ma typ, film albo serial. Plus otwiera szukanie w bazie, więc polecony film dopisuję bez przełączania zakładki.

„Na wieczór” zaczyna się od „Jaki gatunek?”. Wybrany gatunek jest zaznaczony. „Dalej” przechodzi do następnego pytania, strzałka wraca. Na wyniku widać cztery skróty wyboru i sześć tytułów z rokiem. „Dobierz ponownie” losuje inną szóstkę. Stuknięcie tytułu otwiera jego ekran.

Biblioteka grupuje seanse miesiącami. W marcu 2026 Dune: Part Two jest obejrzane, z datą i oceną 9/10, a The Bear jest w trakcie, z odcinkami S02E04–E06. W styczniu ten sam film wraca z inną datą i z tą samą oceną.

Szukanie w bazie, po plusie, pokazuje trafienia z internetu. Dune: Part Two i Dune mają plakietkę „Obejrzane”, bo już są w bibliotece. Dune: Prophecy ma szarą plakietkę „Nieobejrzane”. Wejście w wynik otwiera ten sam ekran tytułu.

Na tytule filmu widać czas trwania i ocenę widzów, moją ocenę 9/10, opis oraz dwa seanse, z czego jeden z miejscem Kraków. Na dole są „Do obejrzenia” i „Obejrzane”. Na tytule serialu zamiast czasu są sezony, ocena jest jeszcze pusta, a seans ma odcinki i miejsce. Tam statusów jest trzy i zaznaczone jest „W trakcie”. „Dopisz seans” otwiera formularz. Zwiastun i ścieżka dźwiękowa służą do odtworzenia materiału wbudowanego w aplikację.

Nowy seans pyta o datę, co obejrzane, zdjęcie i miejsce. Dla filmu wpisane jest „Cały film”, zdjęcie to bilet albo kadr, a miejsce, na przykład Kraków, bierze się z telefonu. Przy serialu w tym samym polu wpisuję odcinki. „Zapisz seans” wraca do tytułu.

Po zamknięciu aplikacji listy, oceny, seanse, zdjęcia i miejsca zostają zapisane.

## Diagram ERD

![Mój wykres](./Diagram.png)

## Opis  tabel

### Kinownik - opis tabel
W aplikacji jest pięć tabel. Zapisany film albo serial siedzi w Title. Każde oglądanie jest osobnym wierszem w Session. Miejsce jest w Place, gatunek w Genre. TitleGenre łączy tytuł z gatunkiem.

#### Title
Jeden wiersz to jeden zapisany film albo serial. Oba typy są w jednej tabeli, bo mają jeden ekran. Status i moja ocena należą do całego tytułu.

* id, int. Numer tego wiersza w aplikacji. Po nim poznajemy tytuł w innych tabelach.

* tmdbId, int, może być puste. Numer tego samego tytułu w bazie TMDb. Puste, gdy tytuł nie pochodzi stamtąd, na przykład próbny tytuł dopisany z przycisku.

* name, varchar. Nazwa wyświetlana na liście i na ekranie tytułu.

* year, varchar. Rok jako napis, na przykład 2024. Pokazujemy go obok nazwy. Nie liczymy na nim, więc nie jest liczbą.

* type, varchar. film albo serial. Od tego zależy, czy niżej widać minuty, czy sezony.

* description, text. Krótki opis.

* audienceRating, varchar. Ocena widzów z TMDb, na przykład 8.6. Trzymamy ją jako napis, bo tylko ją pokazujemy.

* myRating, int, może być puste. Moja ocena, liczba do 10. Pusta, dopóki jej nie wystawię. Jest przy tytule, bo dotyczy całego filmu, a nie jednego wieczoru.

* status, varchar. Jeden stan całego tytułu: Do obejrzenia, W trakcie albo Obejrzane. Jedno pole, więc tytuł ma jeden stan.

* runtimeOrSeasons, varchar. Jedna linijka na ekranie. Przy filmie „166 min”, przy serialu „3 sezony”.

* posterPath, varchar, może być puste. Ścieżka do jednego plakatu zapisanego w telefonie. Dzięki temu tytuł widać bez internetu. Plakat jest jeden na tytuł, więc nie ma osobnej tabeli zdjęć plakatu.

* trailerKey, varchar, może być puste. Krótki klucz zwiastuna na YouTube, brany z TMDb. To nie jest cały adres. Aplikacja składa z niego odtwarzanie.

* soundtrackPath, varchar, może być puste. Ścieżka do pliku dźwiękowego w telefonie. Ma działać bez sieci. Puste, gdy pliku jeszcze nie ma.



#### Session
Jeden wiersz to jedno oglądanie. Ten sam film może mieć kilka seansów.

* id, int. Numer seansu.

* titleId, int. Który tytuł był oglądany. Wskazuje id z Title. Jeden tytuł ma wiele seansów.

* date, date. Dzień seansu. Biblioteka grupuje po tym dniu, miesiącami.

* watchedRange, varchar. Co tego dnia obejrzane. Przy filmie „Cały film”, przy serialu na przykład „S02E04–E06”. Formularz seansu ma jedno takie pytanie, więc jest jedno pole tekstowe.

* placeId, int, może być puste. Które miejsce. Wskazuje id z Place. Puste, gdy seans nie ma miejsca.

* photoPath, varchar, może być puste. Ścieżka do zdjęcia z tego seansu: bilet albo kadr. To inne zdjęcie niż plakat. Puste, gdy zdjęcia nie dodano.

#### Place
Miejsce jest osobną tabelą, bo kilka seansów może być w Krakowie albo w domu. 

* id, int. Numer miejsca.

* name, varchar. Nazwa, na przykład Kraków albo Dom.

* latitude, decimal(9,6), może być puste. Szerokość geograficzna z telefonu. Pusta, gdy miejsce jest wpisane bez GPS, tak jak Dom.

* longitude, decimal(9,6), może być puste. Długość geograficzna. Też pusta bez GPS. Sześć miejsc po przecinku wystarcza, żeby wskazać to samo miejsce na mapie.

#### Genre
Słownik gatunków. Nazwa gatunku jest zapisana raz, a nie od nowa przy każdym filmie.

* id, int. Numer gatunku w tej aplikacji.

* name, varchar. Nazwa po polsku, na przykład Sci-fi albo Dramat.

* tmdbId, int, może być puste. Numer tego gatunku w TMDb, żeby połączyć go z wynikami z internetu. Puste, gdy gatunek jest tylko lokalny.

#### TitleGenre
Tabela łącząca. Dune: Part Two jest jednocześnie dramatem i sci-fi. Sci-fi pasuje też do Interstellar i do Dune: Prophecy. 

* titleId, int. Który tytuł. Wskazuje id z Title.

* genreId, int. Który gatunek. Wskazuje id z Genre.

## Opis viewmodeli

### Kinownik - opis viewmodeli

Jest sześć ViewModeli, po jednym na ekran. Lista, filtr, otwarty tytuł i odpowiedzi na pytania żyją w ViewModelu, więc przeżywają przerysowanie i obrót telefonu. Zapis na dysk idzie przez repozytorium do bazy. Pytania na wieczór i wyniki szukania nie są zapisywane, dopóki tytuł nie zostanie dodany.

#### WatchlistViewModel
Ekran „Do obejrzenia”. Nie dostaje argumentu.

* titles. Tytuły ze statusem Do obejrzenia. Po dopisaniu wiersza lista sama się odświeża.

#### EveningViewModel
Ekran „Na wieczór”. Prowadzi przez cztery pytania i na końcu pokazuje sześć tytułów. Odpowiedzi znikają razem z ekranem. Nie ma dla nich tabeli.

* step. Które pytanie jest na wierzchu: gatunek, typ, dekada albo ocena widzów.

* genre. Wybrany gatunek.

* type. Film albo serial.

* decade. Dekada premiery, na przykład lata 90. albo 2010. Dla filmu jest to rok premiery, dla serialu rok pierwszego odcinka.

* rating. Minimalna ocena widzów.

* proposals. Sześć tytułów z TMDb dobranych do tych czterech odpowiedzi. „Dobierz ponownie” losuje inną szóstkę.

#### LibraryViewModel
Ekran „Biblioteka”. Nie dostaje argumentu. Seanse są ułożone od najnowszej daty i grupowane miesiącami.

* sessions. Wszystkie seanse.

* titles. Tytuły, żeby przy seansie pokazać nazwę, status i moją ocenę. Dwa seanse Diuny pokazują tę samą ocenę, bo ocena jest na tytule.

* places. Miejsca, żeby pokazać nazwę, na przykład Kraków albo Dom.

* query. Tekst z pola „Szukaj tytułu w bibliotece”. Zostaje tylko na tym ekranie.

* visibleSessions(). Seanse, których nazwa tytułu zawiera ten tekst.

#### SearchViewModel
Ekran „Szukaj”, otwierany plusem. Wyniki pochodzą z TMDb. Zapis tytułu ściąga plakat na telefon i dopisuje wiersz do Title, więc potem widać go bez internetu.

* query. Wpisana nazwa.

* results. Trafienia z internetu: nazwa, rok, numer TMDb i plakat.

* localTitles. Tytuły już zapisane u mnie. Po nich wynik dostaje plakietkę „Obejrzane”, „W trakcie” albo „Nieobejrzane”.

#### TitleViewModel
Ekran jednego tytułu. Dostaje numer z trasy, na przykład title/1. Jest do tego TitleViewModelFactory, bo zwykłe utworzenie ViewModelu nie umie podać numeru. Film 1 i film 3 mają osobne obiekty.

* title. Zapisany film albo serial: nazwa, rok, typ, opis, czas albo sezony, ocena widzów, moja ocena, status, plakat, klucz zwiastuna i ścieżka dźwiękowa. Puste, gdy takiego numeru nie ma.

* sessions. Seanse tego tytułu, od najnowszego. Przy każdym widać datę, zakres („Cały film” albo odcinki) i miejsce.

* places. Miejsca do nazw przy seansach.

* genres. Słownik gatunków.

* titleGenres. Powiązania tego tytułu z gatunkami. Składają się w jeden napis, na przykład „Dramat, Sci-fi”.

Zmiana mojej oceny, opisu i statusu zapisuje się na tym tytule. Zwiastun i ścieżka dźwiękowa odtwarzają się z pól tego samego wiersza.

#### SessionViewModel
Ekran „Nowy seans”. Dostaje numer tytułu, do którego dopisuje oglądanie. Po zapisie wraca na ekran tego tytułu.

* titleId. Który tytuł dostaje nowy seans.

* date. Dzień w postaci RRRR-MM-DD.

* watchedRange. Co obejrzane. Przy filmie „Cały film”, przy serialu na przykład „S02E04–E06”.

* photoPath. Ścieżka do zdjęcia z aparatu, biletu albo kadru. Pusta, gdy zdjęcia nie ma albo uprawnienie zostało odmówione.

* placeName. Nazwa miejsca, na przykład Kraków albo Dom.

* latitude. Szerokość z telefonu. Pusta bez GPS.

* longitude. Długość z telefonu. Pusta bez GPS.

Zapis tworzy wiersz Session. Gdy miejsce jest nowe, najpierw powstaje wiersz Place, a seans dostaje jego numer. Seans da się zapisać bez zdjęcia i bez miejsca.
