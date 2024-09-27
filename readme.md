# Tutorial APAP

## Authors

* **Galen Taris Bariqi** - *2206029052* - *B* 

## Tutorial 1
### Apa yang telah saya pelajari hari ini
Tutorial 2 membawa pemahaman yang lebih mendalam bagi saya terutama tentang arsitektur Model-View-Controller (MVC) dalam konteks Spring Boot. Model bertugas sebagai representasi data, View menangani presentasi, dan Controller sebagai penghubung antara user input dan backend logic. Melalui latihan, saya belajar bagaimana komponen-komponen ini berinteraksi secara praktis. Tutorial juga menekankan pentingnya memisahkan business logic dari controller ke service layer, yang memfasilitasi pengelolaan dan pemeliharaan kode yang lebih baik. Penggunaan DTO untuk transfer data antar lapisan aplikasi memberikan contoh nyata dari prinsip-prinsip desain software yang baik, seperti encapsulation dan separation of concerns. Implementasi fitur-fitur seperti create, update, dan delete dalam konteks proyek nyata membantu memahami konsep tersebut secara aplikatif.
### GitLab
1. Apa itu Issue Tracker? Apa saja masalah yang dapat diselesaikan dengan fitur Issue?
Jawab: 
Issue Tracker adalah sebuah alat yang digunakan dalam pengembangan perangkat lunak untuk melacak masalah, peningkatan fitur, dan tugas lainnya yang diperlukan dalam proyek. Fitur ini memungkinkan pengguna untuk melaporkan bug, mengusulkan fitur baru, dan menyediakan tempat untuk diskusi terkait tugas-tugas tersebut, memastikan bahwa tiap masalah dapat dipantau dan diselesaikan secara sistematis dan terorganisir.

2. Saat membuat Merge Request, terdapat 2 merge options. Jelaskan fungsi dari kedua pilihan tersebut! Mengapa hanya squash yang diceklis?
Jawab:
Saat membuat Merge Request, terdapat dua opsi merge yaitu "Merge Commit" dan "Squash and Merge". "Merge Commit" mempertahankan semua commit sejarah dari branch fitur ke branch target, sedangkan "Squash and Merge" mengkombinasikan semua commit pada branch fitur menjadi satu commit sebelum digabungkan. Opsi squash seringkali diceklis untuk menjaga riwayat branch target agar tetap bersih dan terorganisir dengan mengurangi jumlah commit yang tidak perlu, sehingga memudahkan proses review kode dan pelacakan perubahan.

3. Apa keunggulan menggunakan Version Control System seperti Git dalam pengembangan suatu aplikasi?
Spring
Jawab:
Keunggulan menggunakan Version Control System seperti Git dalam pengembangan aplikasi meliputi kemampuan untuk melacak perubahan kode secara detail, memfasilitasi kolaborasi antara banyak pengembang, dan mengurangi risiko konflik kode. Git memungkinkan developer untuk bekerja pada berbagai cabang (branch) secara independen, menyederhanakan eksperimen dan integrasi fitur baru tanpa mengganggu basis kode utama, serta menyediakan fitur rollback untuk kembali ke versi sebelumnya jika diperlukan, yang semua ini meningkatkan efisiensi dan keamanan dalam pengembangan aplikasi.

### Spring
4. Apa itu Gradle? Mengapa kita menggunakan Gradle? Apakah ada alternatif dari Gradle?
Jawab:
Gradle adalah sebuah sistem otomasi build yang digunakan untuk mengotomatisasi proses build, testing, deployment, dan pengemasan perangkat lunak. Gradle digunakan karena fleksibilitasnya dalam mendukung berbagai bahasa dan teknologi, efisiensinya yang tinggi berkat cache dan paralelisasi tugas, serta dukungan yang kuat untuk dependensi manajemen dan konfigurasi custom. Alternatif dari Gradle antara lain Maven dan Apache Ant, yang juga populer di kalangan pengembang Java.

5. Apa perbedaan dari @RequestParam dan @PathVariable?
Jawab:
@RequestParam dan @PathVariable adalah anotasi yang digunakan di Spring Framework untuk menangani data yang dikirim melalui HTTP request. @RequestParam digunakan untuk mengekstrak nilai dari parameter query dalam URL, sedangkan @PathVariable digunakan untuk mengekstrak nilai dari template URI, misalnya dalam RESTful web services.

6. Apa itu DTO? Apakah DTO harus selalu digunakan? Kapan sebaiknya kita menggunakan DTO?
Jawab:
DTO, atau Data Transfer Object, adalah sebuah objek yang digunakan untuk mengemas data dan mengirimkannya antar proses atau aplikasi. Penggunaan DTO tidak selalu wajib tetapi sangat direkomendasikan ketika perlu mengisolasi lapisan logika bisnis dari model domain, atau ketika perlu menyesuaikan format data yang dikirim antara klien dan server. DTO sangat berguna untuk meningkatkan keamanan, mengurangi penggunaan bandwidth, dan menyederhanakan objek yang dikirim atau diterima.

7. Jelaskan bagaimana alur ketika kita menjalankan http://localhost:8080/roman-converter/MMXXIV sampai dengan muncul keluarannya di browser!
Jawab:
Ketika menjalankan URL http://localhost:8080/roman-converter/MMXXIV, prosesnya dimulai dengan Spring Boot yang menginterpretasikan URL dan metode pada controller yang sesuai dengan path /roman-converter/{roman}. Metode ini akan mengambil string "MMXXIV" sebagai @PathVariable, memproses konversinya melalui kelas RomanConverter, lalu mengembalikan hasilnya ke view-conversion-result.html untuk ditampilkan di browser.

8. Jelaskan bagaimana alur ketika kita menjalankan http://localhost:8080/roman-converter?roman=MMXXIV sampai dengan muncul keluarannya di browser!
Jawab:
Ketika menjalankan URL http://localhost:8080/roman-converter?roman=MMXXIV, permintaan tersebut akan diproses oleh metode controller yang menerima @RequestParam(value = "roman"). Ini berarti nilai "MMXXIV" akan diekstrak dari query parameter dan dikonversi menggunakan kelas RomanConverter. Hasilnya kemudian ditampilkan melalui view-conversion-result.html.

9. Jelaskan bagaimana alur ketika kita menjalankan http://localhost:8080/convert sampai dengan muncul keluarannya di browser!
Jawab: 
Ketika menjalankan URL http://localhost:8080/convert, pengguna diarahkan ke halaman form yang ditentukan oleh form.html. Form ini meminta pengguna untuk memasukkan nilai Romawi yang ingin dikonversi. Setelah form disubmit, data tersebut diproses oleh metode POST yang mengambil input, melakukan konversi melalui RomanConverter, dan mengembalikan hasil konversi yang ditampilkan di view-conversion-result.html.

10. Pada Tutorial 1 - Panduan bagian Spring Boot > VS Code / IDE > langkah 4, kita mendapati error. Apa penyebabnya? Tip: Kamu bisa melihat commit dengan nama `feat: tutorial 1 - initialize spring boot project` untuk melihat versi kode di langkah tersebut.
Jawab: 
Kesalahan yang terjadi pada "Tutorial 1 - Panduan bagian Spring Boot > VS Code / IDE > langkah 4" mungkin disebabkan oleh konfigurasi proyek atau dependensi yang salah pada file pom.xml atau build.gradle dalam commit feat: tutorial 1 - initialize spring boot project. Kesalahan umum termasuk versi Spring Boot yang tidak kompatibel, kesalahan dalam nama paket atau struktur direktori yang tidak mengikuti konvensi Spring Boot, atau kesalahan dalam menentukan main class di file konfigurasi.

### Apa yang belum saya pahami
(tuliskan apa saja yang kurang Anda mengerti, Anda dapat mencentang apabila Anda sudah mengerti dikemudian hari, dan tambahkan tulisan yang membuat Anda mengerti)
- Saya masih belum familiar dengan penggunaan controller dibanding urls.py di Django


## Tutorial 2
### Apa yang telah saya pelajari hari ini
(Anda boleh menambahkan catatan apapun di bagian ini.Masukkan juga pertanyaan yang diikuti jawaban di setiap nomor, contoh seperti dibawah.)
### PERTANYAAN

1. Jelaskan kegunaan DTO pada proyek ini? Apakah bisa jika sebuah proyek tidak menggunakan DTO sama sekali?

Jawaban:
DTO (atau Data Transfer Object) berperan penting dalam mempermudah pengelolaan data antar komponen atau lapisan dalam sebuah aplikasi. Dengan menggunakan DTO, pengembang dapat merancang antarmuka yang lebih bersih dan terfokus karena DTO memungkinkan pemisahan data yang perlu ditransfer dari logika bisnis yang kompleks. Hal ini memudahkan validasi dan pemetaan data serta meningkatkan keamanan dengan membatasi eksposur data yang sensitif atau tidak perlu. DTO juga berguna dalam mengurangi jumlah panggilan metode yang bisa meningkatkan performa aplikasi terutama pada sistem yang beroperasi melalui jaringan atau internet.

Bisa saja terdapat situasi di mana aplikasi mungkin tidak memerlukan DTO sama sekali, terutama jika aplikasi tersebut sederhana, tidak memerlukan lapis pemisahan yang ketat, atau jika overhead pengembangan tambahan untuk implementasi DTO tidak dijustifikasi oleh kompleksitas atau kebutuhan keamanan dari aplikasi tersebut.

Referensi:
Fowler, M. (n.d.). Data Transfer object. martinfowler.com. https://martinfowler.com/eaaCatalog/dataTransferObject.html


2. Apa itu UUID? Mengapa UUID digunakan? Pada proyek ini, UUID digunakan sebagai apa?

Jawaban:
UUID (Universally Unique Identifier) merupakan serangkaian angka 128-bit yang diaplikasikan untuk mengidentifikasi secara unik objek dalam sistem komputer. Keunggulan utama dari UUID adalah kemampuannya dalam menciptakan pengenal yang bersifat global unik yang sangat membantu dalam menghindari kemungkinan terjadinya duplikasi data. Dalam proyek ini, UUID digunakan sebagai penanda unik untuk entitas produk agar memastikan bahwa setiap entitas memiliki identitas tersendiri yang tidak akan bertabrakan dengan yang lain.

Referensi:
https://bamsbung.id/blog/apa-itu-uuid-dan-mengapa-berguna/

3. Pada service, mengapa perlu ada pemisahan antara interface dan implementasinya? Apa keuntungan pemisahan tersebut?

Jawaban:
Pemisahan antara interface dan implementasi dalam suatu layanan sangat esensial karena beberapa alasan. Pertama, pemisahan ini menciptakan ketergantungan yang minimal antara komponen dalam sistem yang berarti bahwa perubahan pada satu komponen tidak akan berdampak pada komponen lain yang menggunakan interface yang sama. Kedua, pemisahan ini memfasilitasi polimorfisme, di mana sebuah interface bisa diimplementasikan dalam berbagai cara yang berbeda, memberikan kebebasan lebih dalam pengembangan dan perawatan kode. Ketiga, interface bertindak sebagai kontrak yang memastikan bahwa setiap kelas yang mengimplementasikannya akan menyertakan semua metode yang ditetapkan di dalam interface tersebut.

Referensi:
https://www.petanikode.com/java-oop-interface/

4. Menurut kamu anotasi @Autowired pada class Controller tersebut merupakan implementasi dari konsep apa? Dan jelaskan secara singkat cara kerja @Autowired tersebut dalam konteks service dan controller yang telah kamu buat.

Jawaban:
Anotasi @Autowired dalam kelas Controller adalah contoh dari penerapan Dependency Injection yang digunakan dalam framework Spring. Dependency Injection adalah suatu pola desain di mana objek mendapatkan kebutuhan atau ketergantungan mereka dari luar, bukan menginisiasinya sendiri. Hal ini sangat bermanfaat untuk mengatur ketergantungan di antara objek, serta meningkatkan modularitas dan kemudahan pengujian kode.

Dalam konteks penggunaan pada service dan controller, @Autowired memungkinkan Spring untuk otomatis menyuntikkan (inject) instansi dari bean yang tepat ke dalam suatu field, setter, atau konstruktor. Sebagai contoh, ketika sebuah service dalam controller diberi anotasi @Autowired, Spring akan mencari dan menyuntikkan bean yang cocok dengan tipe service tersebut dari konteks aplikasi ke dalam controller tersebut. Hal ini memudahkan controller untuk memanfaatkan service yang ada tanpa harus membuat instansi baru sendiri.

Referensi:
https://www.javaguides.net/2018/09/spring-autowired-annotation-with-example.html

5.Apa perbedaan @GetMapping dan @PostMapping? Kapan @GetMapping dan @PostMapping digunakan?

Jawaban:
@GetMapping dan @PostMapping berfungsi untuk mengarahkan permintaan HTTP ke metode pengendali yang spesifik. @GetMapping khusus untuk menangani permintaan GET yang sering digunakan untuk meminta data dari server. Sementara itu, @PostMapping ditujukan untuk menangani permintaan POST yang biasa dipakai untuk mengirimkan data ke server guna diproses, termasuk untuk aktivitas seperti pembuatan atau pembaruan sumber daya.

Dengan demikian, @GetMapping digunakan ketika kita ingin mengambil data, sementara @PostMapping digunakan ketika kita ingin mengirim data untuk diproses1.

Referensi:
https://www.geeksforgeeks.org/spring-postmapping-and-getmapping-annotation/

6. Apakah terdapat jenis mapping lain yang dapat digunakan? Jelaskan minimal 3 jenis mapping lain!

Jawaban:
- Anotasi @PutMapping digunakan untuk mengelola permintaan HTTP PUT dalam Spring Framework yang umumnya dipakai untuk memperbarui sumber daya yang telah ada. Sebagai contoh, anotasi ini sering digunakan untuk memperbaharui data pengguna yang sudah tersimpan dalam basis data.

- Anotasi @DeleteMapping berfungsi untuk menangani permintaan HTTP DELETE yang ditujukan untuk menghapus sumber daya dari server. Contohnya, anotasi ini sering digunakan untuk menghapus data pengguna dari server berdasarkan ID mereka.

- Anotasi @PatchMapping digunakan dalam Spring Framework untuk mengelola permintaan HTTP PATCH, yang umumnya bertujuan untuk memperbarui bagian tertentu dari suatu sumber daya. Contoh penggunaannya adalah memperbarui informasi tertentu dari pengguna tanpa harus mengubah seluruh detail data pengguna tersebut.

Referensi:
https://socs.binus.ac.id/2017/10/04/framework-spring-java/

7. Jelaskan proses yang terjadi di controller, model, dan service pada proses create proyek, mulai dari fungsi addFormProyek hingga pengguna menerima halaman success-add-proyek.

Jawaban:
- Controller
Proses dimulai ketika pengguna mengakses fungsi addFormProyek pada controller untuk membuka formulir penambahan proyek baru. Controller ini bertugas menampilkan formulir kepada pengguna. Setelah formulir diisi dan dikirimkan oleh pengguna, controller menerima data melalui metode POST. Controller kemudian melakukan validasi awal atas data tersebut dan, jika data valid, meneruskannya ke lapisan service untuk pemrosesan lebih lanjut.
- Service 
Data yang diterima dari controller diolah, termasuk logika bisnis aplikasi, seperti memeriksa keunikan data proyek dan validasi data tambahan. Service bertanggung jawab untuk memastikan semua persyaratan bisnis dipenuhi sebelum proyek disimpan. Setelah memastikan data lengkap dan valid, service akan membuat instance model proyek dan menyimpannya ke dalam basis data.
- Model
Model proyek merepresentasikan struktur data yang akan disimpan dalam basis data. Model ini bertindak untuk mendefinisikan atribut dari data proyek serta metode untuk interaksi dengan basis data seperti simpan, perbarui, atau hapus.

Setelah proyek berhasil disimpan dalam basis data, controller akan mengarahkan pengguna ke halaman success-add-proyek yang menunjukkan pesan kesuksesan penambahan proyek. 

Referensi:
https://salamadian.com/metode-pengembangan-perangkat-lunak/


8. Jelaskan mengenai th:object!

Jawaban:
Atribut th:object dalam Thymeleaf digunakan untuk menghubungkan objek model dengan formulir HTML. Fungsi ini memungkinkan data dari objek model untuk ditampilkan dalam formulir serta memastikan data yang dimasukkan pengguna ke dalam formulir dapat dikembalikan ke objek model setelah formulir tersebut disubmit.

Referensi:
https://www.baeldung.com/thymeleaf-in-spring-mvc

9. Jelaskan mengenai th:field!
TIPS: Buka “view page source” dari halaman Tambah Proyek di browser. Lakukan screenshot kemudian jelaskan temuan kalian.

Jawaban:
th:field adalah atribut dalam Thymeleaf yang berfungsi untuk mengikat elemen form HTML dengan properti dari model objek dalam Spring Framework. Atribut ini mengelola secara otomatis penyetelan nilai elemen form berdasarkan properti model yang relevan dan menangani pengembalian data dari form ke model objek saat form dikirimkan. Penggunaan th:field memastikan bahwa input dari pengguna pada form HTML langsung terhubung ke model objek di server, yang memudahkan validasi dan pemrosesan data.

Link Screenshot: https://drive.google.com/file/d/1Fpe8iVhEKOf8o56wQIOIKumsgu7mU_My/view?usp=sharing 
Berdasarkan screenshot, terlihat bahwa form yang ditampilkan di browser tidak mengimplementasikan atribut th:field yang digunakan dalam source code Thymeleaf. Hal ini dikarenakan kode yang terlihat dalam browser adalah HTML yang sudah di-render oleh server dan bukan kode Thymeleaf asli. Thymeleaf memproses atribut th:field dan mengubahnya menjadi atribut HTML standar sebelum halaman dikirim ke browser sehingga th:field tidak akan muncul di HTML yang di-render. Atribut th:field pada source code asli digunakan untuk binding data secara otomatis antara form HTML dan objek model di server memastikan data yang diinput pengguna terikat dan terkirim secara tepat sesuai properti yang ditentukan.

Referensi:
https://www.thymeleaf.org/doc/tutorials/2.1/thymeleafspring.html  

10. Apakah terdapat jenis “th” lainnya? Jelaskan minimal 3 jenis “th” lainnya yang kamu temukan!

Jawaban:
- th:text
Atribut ini digunakan untuk menyisipkan teks dinamis ke dalam elemen HTML.

- th:if
Atribut ini digunakan untuk menampilkan atau menyembunyikan elemen HTML berdasarkan kondisi tertentu.

- th:each
Atribut ini digunakan untuk melakukan iterasi atau perulangan pada koleksi data. 

Referensi:
https://docs.spring.io/spring-framework/docs/4.3.20.RELEASE/spring-framework-reference/html/overview.html

### Apa yang belum saya pahami
- Passing value menggunakan thymeleaf


## Tutorial 3
### Apa yang telah saya pelajari hari ini
Saya mempelajari tentang bagaimana menggunakan JPA (Java Persistence API) dalam project Spring Boot untuk mengelola database relasional dengan lebih efisien. Saya belajar cara membuat relasi antar-entitas menggunakan anotasi JPA seperti @OneToMany, @ManyToOne, dan @ManyToMany untuk memetakan relasi satu-ke-banyak, banyak-ke-satu, dan banyak-ke-banyak di antara model seperti Developer, Proyek, dan Pekerja. Saya juga mempelajari cara menggunakan JPA Repository untuk mengabstraksi operasi CRUD tanpa perlu menulis kode boilerplate, serta bagaimana melakukan query secara otomatis menggunakan query methods. Selain itu, saya mengenal penggunaan docker container untuk menjalankan PostgreSQL database secara terisolasi dan bagaimana memanfaatkan Java Faker untuk menghasilkan data palsu guna pengujian. Pengetahuan tentang DTO (Data Transfer Object) juga diperkuat melalui refactoring yang bertujuan untuk meningkatkan keamanan dan efisiensi transfer data antar-sistem.
### PERTANYAAN

1. Jelaskan seluruh configuration properties (application, datasource, jpa) yang terdapat di dalam file application.yml!

Jawaban:
File application.yml mengatur nama aplikasi, koneksi database, dan pengaturan JPA. Aplikasi diberi nama manpromanpro, lalu terhubung ke database PostgreSQL yang berjalan di localhost pada port 15001 dengan database bernama manpromanpro, menggunakan username postgres dan password secret99. Dalam pengaturan JPA, Hibernate diinstruksikan untuk menggunakan PostgreSQLDialect agar sesuai dengan sintaks SQL PostgreSQL, serta properti lob.non_contextual_creation: true digunakan untuk memastikan pembuatan Large Objects (LOB) berjalan dengan baik. Properti ddl-auto: create memastikan Hibernate membuat ulang skema database setiap kali aplikasi dijalankan, yang bermanfaat selama tahap pengembangan untuk memastikan skema selalu sinkron dengan entitas, meskipun pada tahap produksi biasanya diubah untuk mencegah penghapusan data.

Referensi:
https://docs.spring.io/spring-boot/how-to/properties-and-configuration.html

2. Pada tutorial ini, kita menggunakan docker container untuk membentuk database. Apa keuntungan menggunakan docker container dibandingkan tanpa menggunakannya?

Jawaban:
Pada tutorial ini, Docker container digunakan untuk membentuk database memiliki beberapa keuntungan, di antaranya adalah kemudahan dalam pengaturan dan isolasi lingkungan. Dengan Docker, kita bisa menjalankan database di lingkungan yang terisolasi tanpa mengganggu sistem utama, memastikan konsistensi lingkungan antara pengembangan, pengujian, dan produksi. Docker juga memudahkan proses setup karena semua dependensi dan konfigurasi dapat dikemas dalam container, sehingga mengurangi risiko kesalahan konfigurasi dan memungkinkan deploy database di berbagai sistem dengan cepat dan efisien. Selain itu, manajemen versi database menjadi lebih sederhana dengan kemampuan untuk menjalankan berbagai versi database dalam container yang berbeda.

Referensi:
https://dev.to/atharvasiddhabhatti/spring-boot-mysql-database-with-docker-20e2

3. Jelaskan secara singkat apa itu dan kegunaan dari annotation dibawah ini
(@Entity, @Table, @Column)

Jawaban:
Anotasi @Entity, @Table, dan @Column merupakan bagian dari JPA (Java Persistence API) yang digunakan untuk memetakan kelas Java ke tabel dalam database. Anotasi @Entity menandai sebuah kelas sebagai entitas yang mewakili tabel dalam database, di mana setiap instance dari entitas tersebut merupakan satu baris dalam tabel. Anotasi @Table digunakan untuk menentukan nama tabel yang akan dipetakan ke entitas; jika tidak didefinisikan, nama tabel akan sama dengan nama kelas entitas. Sementara itu, anotasi @Column digunakan untuk mendefinisikan properti atau kolom dalam tabel yang sesuai dengan atribut di kelas, memungkinkan kita untuk mengatur detail seperti nama kolom, panjang, apakah kolom nullable, unik, dan sebagainya. Dengan ketiga anotasi ini, kita bisa mengontrol bagaimana entitas Java berinteraksi dengan struktur dan skema database secara lebih detail dan fleksibel.

Referensi:
https://www.geeksforgeeks.org/spring-data-jpa-attributes-of-column-annotation-with-example/

4. Pada model, kita dapat menentukan relasi antarmodel dengan menggunakan JPA Annotation. Sebutkan seluruh JPA Annotation yang dapat digunakan untuk mendefinisikan relasi antarmodel beserta perbedaannya!

Jawaban:
Dalam model pada tutorial, terdapat beberapa anotasi JPA yang digunakan untuk mendefinisikan relasi antar-entitas. Anotasi @OneToMany digunakan dalam kelas Developer untuk merepresentasikan relasi satu-ke-banyak, di mana satu developer dapat mengelola banyak proyek. Dalam hal ini, properti mappedBy menunjukkan bahwa relasi ini dimiliki oleh entitas Proyek, dan developer bertindak sebagai pemilik dari proyek-proyek tersebut. Relasi ini mencerminkan hubungan satu entitas induk dengan banyak entitas anak dalam skema database relasional.

Anotasi @ManyToOne diterapkan pada kelas Proyek untuk menyatakan relasi banyak-ke-satu, di mana banyak proyek dapat dimiliki oleh satu developer. Relasi ini sering digunakan dalam konteks di mana setiap entitas proyek hanya dapat memiliki satu entitas developer yang mengelola, dan ini adalah kebalikan dari relasi satu-ke-banyak. Penggunaan anotasi ini mempermudah pengelolaan data di mana banyak entitas terkait dengan satu entitas utama.

Anotasi @ManyToMany digunakan dalam kelas Pekerja dan Proyek untuk mendefinisikan relasi banyak-ke-banyak. Dalam relasi ini, banyak pekerja dapat bekerja pada banyak proyek, dan sebaliknya, banyak proyek dapat melibatkan banyak pekerja. Untuk mengimplementasikan relasi ini, diperlukan tabel perantara yang ditentukan menggunakan @JoinTable. Dalam kasus ini, tabel perantara pekerja_proyek digunakan untuk menyimpan pasangan pekerja dan proyek, memetakan relasi antara entitas Pekerja dan Proyek.

Referensi:
https://www.baeldung.com/jpa-one-to-one
https://attacomsian.com/blog/spring-data-jpa-one-to-many-mapping 
https://www.baeldung.com/jpa-many-to-many

5. Jelaskan kegunaan annotation tersebut beserta seluruh parameternya!

Jawaban:
Anotasi JPA seperti @OneToMany, @ManyToOne, dan @ManyToMany digunakan untuk mendefinisikan relasi antar entitas dalam database. Anotasi @OneToMany merepresentasikan relasi satu-ke-banyak, di mana satu entitas induk dapat memiliki banyak entitas anak, dengan parameter seperti mappedBy untuk menunjukkan relasi dimiliki entitas lain, fetch untuk menentukan strategi pemuatan data (LAZY atau EAGER), serta cascade untuk mengatur perilaku operasi cascade. Anotasi @ManyToOne mendefinisikan relasi banyak-ke-satu, yang memungkinkan banyak entitas anak terkait dengan satu entitas induk, dengan parameter serupa seperti fetch, optional, dan cascade. Sementara itu, @ManyToMany digunakan untuk relasi banyak-ke-banyak, yang biasanya melibatkan tabel perantara melalui @JoinTable, dengan parameter name untuk nama tabel, joinColumns, dan inverseJoinColumns untuk mengatur kolom penghubung antar entitas. Setiap anotasi ini memungkinkan kontrol detail terhadap relasi data dan perilaku entitas dalam skema basis data relasional.

Referensi:
https://www.baeldung.com/jpa-one-to-one
https://attacomsian.com/blog/spring-data-jpa-one-to-many-mapping 
https://www.baeldung.com/jpa-many-to-many

6. Jelaskan mengapa kita harus membentuk JPA Repository!

Jawaban:
Membentuk JPA Repository sangat penting karena menyediakan abstraksi CRUD (Create, Read, Update, Delete) dasar tanpa perlu menulis kode boilerplate, sehingga mempercepat dan memudahkan proses pengembangan aplikasi. JPA Repository juga mendukung metode query otomatis dengan hanya menamainya sesuai pola tertentu, sehingga Spring Data JPA dapat secara otomatis menghasilkan implementasi untuk query tersebut. Selain itu, JPA Repository memfasilitasi paging dan sorting untuk pengelolaan data dalam jumlah besar. Dengan integrasi yang baik dalam ekosistem Spring, repository ini mendukung fitur seperti transaksi, validasi, dan keamanan, memudahkan pengembang dalam mengelola aspek-aspek penting aplikasi. Pengembang juga dapat menambahkan implementasi kustom jika metode bawaan tidak mencukupi kebutuhan, serta memanfaatkan spesifikasi untuk query yang lebih kompleks dan dinamis. Terakhir, dukungan terhadap keamanan dan manajemen transaksi membuat JPA Repository menjadi alat yang efisien dan andal dalam mengelola operasi basis data.

Referensi:
https://docs.spring.io/spring-data/jpa/reference/repositories/custom-implementations.html

7. Sebutkan beberapa alternatif dari Java Faker!

Jawaban:
Beberapa alternatif dari Java Faker yang dapat digunakan untuk menghasilkan data palsu dalam aplikasi Java meliputi berbagai library yang menawarkan fitur serupa. Datafaker adalah salah satu pilihan yang mirip dengan Java Faker, mendukung Java, Kotlin, dan Groovy untuk menghasilkan beragam data palsu. MockNeat merupakan library modern dengan API yang mudah digunakan dan mendukung banyak tipe data. Untuk pengujian unit, Instancio sangat bermanfaat karena dapat menghasilkan objek kompleks yang sepenuhnya terisi. Selain itu, meskipun Faker.js ditujukan untuk aplikasi JavaScript, library ini populer dan sering digunakan dalam proyek berbasis JavaScript. Kaitai Struct adalah opsi lain yang berguna untuk menghasilkan parser data biner dalam berbagai bahasa termasuk Java. Hypersistence Utils, meski dikenal sebagai utilitas untuk Spring dan Hibernate, juga menyediakan fitur untuk menghasilkan data palsu. jqwik memungkinkan pengujian berbasis properti di platform JUnit, sedangkan Awaitility cocok untuk pengujian asinkron di Java, membantu menghasilkan data pengujian sesuai dengan kondisi asinkron.

Referensi:
https://www.baeldung.com/java-faker

### Apa yang belum saya pahami
- Hal baru pada application.yml


## Tutorial 4
### Apa yang telah saya pelajari hari ini
Dari Tutorial 4, saya mendapatkan pemahaman tentang pentingnya lapisan presentasi dalam pengembangan aplikasi perusahaan, yang melibatkan penggunaan framework seperti Spring Boot dan Thymeleaf untuk membuat antarmuka pengguna yang dinamis dan interaktif. Saya juga belajar tentang penggunaan Spring Profiles, yang memungkinkan pengembang untuk mengatur konfigurasi berbeda untuk berbagai lingkungan seperti development dan production. Selain itu, file ini menjelaskan langkah-langkah teknis dalam menggunakan file statis, membuat form dinamis, dan mengelola error handling dengan Thymeleaf untuk meningkatkan pengalaman pengguna. Terakhir, tutorial ini menekankan pentingnya pengaturan lingkungan yang tepat, serta pengelolaan entitas many-to-many dalam aplikasi dengan pendekatan ORM JPA.

### PERTANYAAN

1. Jelaskan apa yang terjadi ketika pengguna mengakses URL yang tidak valid? (Contoh: localhost:8080/abcde)

Jawaban:
Ketika pengguna mengakses URL yang tidak valid, seperti localhost:8080/abcde, server biasanya akan mengembalikan kode status HTTP 404 (Not Found) yang menunjukkan bahwa halaman atau resource yang diminta tidak ditemukan. Namun, dalam aplikasi modern seperti yang menggunakan Spring Boot, pengembang dapat mendefinisikan halaman kesalahan khusus seperti 404.html untuk memberikan pesan yang lebih ramah pengguna. Pengembang juga bisa menggunakan anotasi @ControllerAdvice untuk menangani berbagai jenis kesalahan dan memberikan pengalaman yang lebih baik kepada pengguna. Selain itu, mekanisme redirection atau fallback URL dapat digunakan untuk mengarahkan pengguna ke halaman yang relevan. Semua kesalahan ini juga biasanya dicatat dalam log untuk keperluan debugging, memberikan informasi lebih rinci seperti stack trace untuk membantu pengembang memperbaiki masalah. Jika ada kesalahan dalam format URL, framework seperti Spring Boot juga dapat memberikan respons kesalahan validasi yang lebih spesifik.

Referensi:
https://www.hostinger.co.id/tutorial/error-401-unauthorized

2. Apa yang dimaksud dengan spring profiles dan apa kegunaannya?

Jawaban:
Spring Profiles adalah fitur penting dalam framework Spring yang memungkinkan kita mengelompokkan dan memisahkan konfigurasi aplikasi berdasarkan lingkungan seperti pengembangan (dev), pengujian (test), atau produksi (prod). Dengan Spring Profiles, kita dapat mengaktifkan konfigurasi khusus yang sesuai dengan lingkungan tertentu, sehingga mempermudah pengelolaan aplikasi di berbagai tahapan pengembangan tanpa perlu mengubah kode sumber secara langsung. Kegunaan utamanya adalah untuk memisahkan konfigurasi antara lingkungan yang berbeda, seperti database, security, atau service dependencies, yang hanya aktif di lingkungan tertentu. Misalnya, profil pengembangan dapat menggunakan database lokal, sedangkan profil produksi terhubung ke database cloud. Aktivasi profil ini dapat dilakukan melalui anotasi @Profile pada bean atau pengaturan di file application.properties, application.yml, maupun parameter konteks. Selain memberikan fleksibilitas dalam konfigurasi, Spring Profiles juga meningkatkan keamanan dan pemeliharaan aplikasi karena menghindari hardcoding konfigurasi sensitif yang dapat berubah di setiap lingkungan. Hal ini memungkinkan aplikasi berperilaku secara konsisten dan tepat di setiap lingkungan yang digunakan.

Referensi:
https://www.baeldung.com/spring-profiles

3. Jelaskan cara kerja “th:include” dan juga “th:replace” dan apa hubungan antar keduanya?

Jawaban:
Dalam Thymeleaf, atribut th:include dan th:replace digunakan untuk menyertakan fragmen dari template lain ke dalam template yang sedang dirender, namun ada perbedaan cara kerjanya. th:include menyertakan konten dari fragmen yang ditentukan ke dalam elemen host tanpa menggantikan elemen host itu sendiri, sehingga elemen host tetap ada di output akhir dan hanya isi fragmen yang ditambahkan sebagai anak elemen host. Sebaliknya, th:replace menggantikan elemen host sepenuhnya dengan fragmen yang ditentukan, sehingga elemen host asli dihapus dari output dan digantikan oleh konten fragmen. Hubungan antara keduanya adalah bahwa keduanya digunakan untuk modularisasi dan reusable template, membantu pengembang dalam membuat komponen-komponen seperti header, footer, atau navigasi secara efisien. Namun, perbedaan utama terletak pada cara penyertaan konten; th:include hanya menambahkan konten ke elemen yang ada, sedangkan th:replace sepenuhnya menggantikan elemen host dengan fragmen yang baru.

Referensi:
https://www.thymeleaf.org/doc/articles/layouts.html

4. Apakah ada format lain dalam menuliskan konfigurasi pada spring boot selain dalam format yml? Jika ada, sebutkan dan jelaskan perbedaannya!

Jawaban:
Selain menggunakan format YAML (application.yml), Spring Boot juga mendukung format lain untuk menuliskan konfigurasi, yaitu file properti (application.properties), variabel lingkungan (environment variables), dan argumen baris perintah (command-line arguments). File properti menggunakan format key-value yang sederhana dan mudah dipahami, namun kurang ideal untuk konfigurasi yang kompleks dan hierarkis karena tidak mendukung struktur yang dalam. Sebaliknya, YAML mendukung struktur data yang lebih kompleks, sehingga cocok untuk konfigurasi yang lebih rumit. Variabel lingkungan memungkinkan konfigurasi dilakukan melalui sistem operasi tanpa perlu mengubah file aplikasi, sehingga berguna di berbagai lingkungan seperti pengembangan, pengujian, dan produksi. Argumen baris perintah memberikan fleksibilitas tambahan dengan memungkinkan konfigurasi sementara langsung saat aplikasi dijalankan, cocok untuk pengujian cepat. Perbedaan utama di antara format-format ini terletak pada kesederhanaan, kemudahan penggunaan, dan kemampuannya menangani konfigurasi yang lebih kompleks serta fleksibilitas pengelolaannya di berbagai lingkungan.

Referensi:
https://www.baeldung.com/spring-boot-yaml-vs-properties

5. Mengapa kita memerlukan dua environment yang berbeda (dev & prod), dan apa implikasinya jika tidak dibuat demikian?

Jawaban:
Memiliki dua environment yang berbeda, yaitu development (dev) dan production (prod), sangat penting untuk memastikan bahwa proses pengembangan dan pengujian aplikasi dilakukan secara terpisah dari lingkungan produksi yang digunakan oleh pengguna akhir. Di dev environment, pengembang dapat menulis, menguji, dan memodifikasi kode tanpa mengganggu kestabilan aplikasi yang sudah berjalan di prod. Hal ini juga memungkinkan pengembang menggunakan data uji atau dummy yang tidak sensitif, sehingga menghindari risiko kebocoran data yang ada di prod. Selain itu, memisahkan environment memastikan bahwa pengujian dilakukan di kondisi yang mendekati kenyataan, memberikan jaminan bahwa aplikasi akan berjalan baik ketika di-deploy ke prod. Jika tidak ada pemisahan environment, risiko keamanan meningkat, karena data sensitif dapat terekspos di dev, pengguna akhir bisa terkena gangguan, bug, atau downtime yang disebabkan oleh pengembangan langsung di prod, dan debugging menjadi lebih rumit karena setiap perubahan langsung mempengaruhi lingkungan produksi. Dengan demikian, pemisahan environment dev dan prod memastikan pengembangan yang lebih aman, stabil, dan memungkinkan pengujian yang memadai sebelum aplikasi benar-benar digunakan oleh pengguna.

Referensi:
https://webisoft.com/articles/dev-vs-prod/

6. Apa saja error yang mungkin terjadi pada aplikasi yang sudah dibuat? Berikan penjelasan dan sebutkan minimal dua jenis error.

Jawaban:
Dalam pengembangan perangkat lunak, terdapat berbagai jenis error yang dapat terjadi pada aplikasi yang sudah dibuat, di antaranya adalah runtime error dan syntax error. Runtime error terjadi ketika aplikasi sedang dijalankan dan disebabkan oleh situasi tak terduga seperti pembagian dengan nol atau mengakses indeks array yang tidak valid, yang dapat menyebabkan program berhenti secara tiba-tiba. Untuk mengatasi runtime error, biasanya digunakan teknik penanganan exception dengan blok try-catch untuk mengantisipasi kondisi yang menyebabkan error. Sementara itu, syntax error terjadi ketika aturan sintaksis bahasa pemrograman dilanggar, seperti hilangnya tanda kurung atau penulisan struktur kode yang salah. Kesalahan ini biasanya terdeteksi oleh compiler atau interpreter saat proses kompilasi atau interpretasi berlangsung. IDE modern dengan fitur syntax highlighting dan auto-completion dapat membantu mendeteksi dan mencegah syntax error. Selain kedua error tersebut, ada juga logical error yang disebabkan oleh kesalahan dalam logika program yang menghasilkan output tidak sesuai, serta compilation error yang terjadi saat kode sumber gagal dikompilasi. Dengan memahami jenis-jenis error ini, pengembang dapat lebih mudah mengidentifikasi, mencegah, dan memperbaiki masalah yang muncul dalam aplikasi mereka.

Referensi:
https://www.dicoding.com/blog/8-tipe-bug-dan-error-serta-cara-mengatasi-dan-mencegahnya/

### Apa yang belum saya pahami
- Penggunaan datatable pada nomor 5 di latihan