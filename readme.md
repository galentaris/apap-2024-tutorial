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

## Tutorial 5
### Apa yang telah saya pelajari hari ini
Dari Tutorial 5, saya telah mempelajari konsep dasar pengembangan RESTful API menggunakan Spring Boot, termasuk bagaimana melakukan operasi CRUD melalui berbagai HTTP methods seperti GET, POST, PUT, dan DELETE. Saya juga memahami pentingnya penggunaan WebClient untuk melakukan request secara non-blocking serta peran DTO (Data Transfer Object) dalam mengelola respons API. Selain itu, saya belajar bagaimana menggunakan anotasi seperti @ControllerAdvice dan @RestControllerAdvice untuk menangani error secara global, serta memanfaatkan library Jackson untuk serialisasi dan deserialisasi objek Java menjadi JSON.

### PERTANYAAN
1. Sebelumnya kita sudah mengetahui pada saat mengirimkan sebuah HTTP Response perlu memasukkan kode status yang berperan memberikan informasi dari response yang akan diterima. Untuk kode status sendiri dikelompokkan menjadi 5 jenis yaitu kode status dengan awalan 1xx, 2xx, 3xx, 4xx, dan 5xx. Coba jelaskan arti dari masing-masing kode status (selain 2xx) dan kapan kita harus menggunakan kode status tersebut!.

Jawaban:
Dalam protokol HTTP, status kode digunakan untuk memberikan informasi mengenai hasil dari sebuah permintaan yang dilakukan oleh klien kepada server. Kode status ini terbagi dalam lima kategori utama, yakni 1xx (Informational Responses), 2xx (Success Responses), 3xx (Redirection Messages), 4xx (Client Error Responses), dan 5xx (Server Error Responses). Pertama, kode status 1xx atau Informational Responses digunakan untuk memberikan indikasi bahwa permintaan klien telah diterima dan sedang diproses, tetapi belum selesai. Contoh dari kode ini adalah 100 Continue, yang berarti server telah menerima bagian awal dari permintaan dan klien dapat melanjutkan pengiriman sisa permintaan. Selanjutnya, 101 Switching Protocols digunakan ketika server setuju untuk mengubah protokol yang diminta oleh klien, seperti dari HTTP ke WebSocket.

Kemudian, kode status 3xx atau Redirection Messages menunjukkan bahwa klien harus melakukan tindakan lebih lanjut, biasanya mengarahkan ulang ke sumber daya yang berbeda. Kode 301 Moved Permanently misalnya, digunakan ketika sumber daya yang diminta telah dipindahkan secara permanen ke URL baru, sedangkan 302 Found digunakan untuk pengalihan sementara. Ada juga 304 Not Modified, yang menandakan bahwa sumber daya tidak mengalami perubahan sejak permintaan terakhir, sehingga memungkinkan penggunaan cache yang lebih efisien.

Kategori 4xx atau Client Error Responses muncul ketika terjadi kesalahan di pihak klien, seperti kesalahan dalam sintaks permintaan atau autentikasi yang gagal. Contohnya, kode 400 Bad Request digunakan ketika server tidak bisa memahami permintaan karena sintaks yang salah, sementara 401 Unauthorized mengindikasikan bahwa klien belum terautentikasi dengan benar. Jika klien tidak memiliki izin untuk mengakses sumber daya, server akan mengirimkan kode 403 Forbidden. Kode yang paling umum ditemui adalah 404 Not Found, yang berarti sumber daya yang diminta tidak ditemukan di server.

Terakhir, kode status 5xx atau Server Error Responses menandakan bahwa server mengalami kesalahan internal yang menyebabkan kegagalan dalam memproses permintaan. Kode 500 Internal Server Error adalah kesalahan umum yang menunjukkan adanya masalah tak terduga di server. Kode 502 Bad Gateway digunakan ketika server bertindak sebagai perantara dan menerima respons yang tidak valid dari server upstream. Sementara itu, 503 Service Unavailable mengindikasikan bahwa server sedang tidak dapat menangani permintaan karena sibuk atau dalam pemeliharaan sementara. Melalui pemahaman tentang berbagai kategori dan arti kode status ini, pengembang dapat lebih mudah mengidentifikasi masalah dan memberikan respons yang tepat untuk permintaan klien.

Referensi:
https://developer.mozilla.org/en-US/docs/Web/HTTP/Status

2. Jelaskan fungsi dari anotasi @JsonInclude, @JsonFormat, dan @JsonIgnore!.

Jawaban:
Anotasi @JsonInclude digunakan untuk menentukan kondisi kapan properti dari objek Java harus disertakan dalam serialisasi JSON. Sebagai contoh, kita bisa menggunakan @JsonInclude(JsonInclude.Include.NON_NULL) untuk menginstruksikan bahwa properti dengan nilai null tidak perlu disertakan dalam hasil JSON. Ini sangat berguna ketika kita ingin membuat output JSON lebih ringkas dengan hanya menyertakan properti yang memiliki nilai. Misalnya, dalam kelas User yang memiliki properti name dan email, anotasi ini akan memastikan bahwa email hanya disertakan dalam JSON jika nilainya tidak null.

Anotasi @JsonFormat digunakan untuk memformat representasi properti tertentu dalam JSON, khususnya untuk tipe data yang memerlukan format khusus seperti Date atau Number. Misalnya, kita bisa menggunakan @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy") pada properti Date untuk menentukan format tanggal dalam output JSON. Ini sangat berguna untuk memastikan bahwa nilai-nilai properti di-serialize dalam format yang sesuai dengan kebutuhan aplikasi, seperti pengaturan zona waktu atau format numerik yang spesifik.

Terakhir, anotasi @JsonIgnore digunakan untuk mengabaikan properti tertentu ketika melakukan serialisasi dan deserialisasi JSON. Artinya, properti yang diberi anotasi @JsonIgnore tidak akan muncul dalam output JSON dan juga akan diabaikan saat parsing dari JSON ke objek Java. Misalnya, jika kita tidak ingin menyertakan informasi sensitif seperti password dalam JSON ketika mengekspose data pengguna, kita dapat menambahkan anotasi ini pada properti password. Hal ini membantu menjaga privasi dan keamanan dalam aplikasi.

Referensi:
https://www.baeldung.com/java-jsonignore-vs-transient

3. Berikan dua contoh tipe requestBody dan dua contoh tipe responseBody yang dapat digunakan pada RESTful API selain tipe application/json! Serta jelaskan juga kapan sebaiknya menggunakan tipe tersebut!.

Jawaban:
Dalam RESTful API, selain application/json, ada beberapa tipe konten yang dapat digunakan untuk requestBody. Salah satunya adalah application/xml, yang sering digunakan saat berinteraksi dengan sistem legacy atau layanan web enterprise yang membutuhkan struktur data yang lebih kompleks dan terstruktur. Contoh lainnya adalah application/x-www-form-urlencoded, yang biasanya digunakan dalam pengiriman form HTML di web, di mana data dikirim dalam pasangan key-value yang di-encode dalam URL.

Untuk responseBody, dua tipe yang umum digunakan adalah text/plain, yang cocok untuk mengirimkan respons berupa teks sederhana seperti pesan kesalahan atau informasi singkat, serta application/octet-stream, yang digunakan untuk mengirimkan data biner seperti file atau dokumen yang diunduh oleh klien. Pemilihan tipe konten ini tergantung pada kebutuhan aplikasi, seperti pengiriman data terstruktur atau unduhan file biner.

Referensi:
https://www.baeldung.com/spring-request-response-body

4. Jelaskan fungsi dari anotasi @ControllerAdvice dan @RestControllerAdvice!.

Jawaban:
@ControllerAdvice adalah anotasi dalam Spring yang digunakan untuk menangani pengecualian (exception) secara global di seluruh aplikasi Spring MVC. Dengan menggunakan anotasi ini, kita bisa memisahkan logika penanganan error dari controller individual, sehingga membuat kode menjadi lebih bersih dan terorganisir. Misalnya, kita bisa mendefinisikan metode khusus untuk menangani pengecualian umum seperti ResourceNotFoundException atau pengecualian lainnya, dan metode tersebut akan berlaku untuk semua controller di aplikasi. Fungsinya adalah untuk menyediakan mekanisme penanganan error yang konsisten tanpa perlu menduplikasi logika pada tiap controller.

@RestControllerAdvice adalah varian dari @ControllerAdvice yang khusus digunakan dalam aplikasi RESTful berbasis Spring. Anotasi ini menggabungkan fungsionalitas @ControllerAdvice dengan @ResponseBody, yang berarti setiap metode penanganan error akan menghasilkan respons dalam format JSON. Ini sangat bermanfaat dalam aplikasi yang menggunakan API, di mana respons JSON digunakan secara luas. Dengan @RestControllerAdvice, kita bisa memastikan bahwa semua pengecualian yang terjadi di aplikasi RESTful akan ditangani dan dikembalikan dalam format JSON yang konsisten dan mudah diinterpretasi oleh klien.

Referensi:
https://codersee.com/controlleradvice-vs-restcontrolleradvice/

5. Jelaskan fungsi dari object class webClient! Apakah ada alternatif lain yang dapat kita gunakan selain object class webClient

Jawaban:
WebClient adalah kelas dalam Spring yang digunakan untuk melakukan permintaan HTTP secara non-blocking. Ini berarti WebClient memungkinkan aplikasi untuk mengirim permintaan HTTP dan menerima respons tanpa harus menunggu hingga respons diterima sebelum melanjutkan tugas lain. Hal ini membuat WebClient sangat efisien dalam aplikasi yang membutuhkan skalabilitas tinggi, seperti aplikasi reaktif yang perlu menangani banyak permintaan HTTP secara paralel. Selain mendukung berbagai operasi HTTP (GET, POST, PUT, DELETE), WebClient juga memungkinkan pengiriman dan penerimaan data dalam format JSON, XML, atau biner. Fungsinya sangat penting dalam arsitektur aplikasi modern yang membutuhkan komunikasi antar layanan atau pengambilan data dari API eksternal dengan latensi minimal.

Selain WebClient, terdapat beberapa alternatif lain yang dapat digunakan untuk membuat permintaan HTTP. RestTemplate, misalnya, adalah solusi yang lebih sederhana untuk operasi HTTP blocking. RestTemplate lebih cocok untuk aplikasi yang tidak memerlukan pemrosesan reaktif atau non-blocking, tetapi masih sering digunakan dalam proyek-proyek yang lebih tradisional. Alternatif lainnya adalah Apache HttpClient, yang menyediakan kontrol lebih besar atas konfigurasi dan memungkinkan operasi HTTP blocking maupun non-blocking. HttpClient populer digunakan ketika diperlukan fleksibilitas tinggi, seperti mengelola header atau mengelola sesi secara lebih rinci. Meskipun RestTemplate dianggap lebih mudah dipahami, WebClient kini menjadi pilihan utama dalam aplikasi reaktif berkat kemampuannya yang lebih modern dan efisien.

Referensi:
https://www.dicoding.com/blog/8-tipe-bug-dan-error-serta-cara-mengatasi-dan-mencegahnya/

### Apa yang belum saya pahami
- Masih belum biasa dan bingung terkait penggunaan restcontroller, restservice karena terlalu banyak folder sehingga proses development terhambat

## Tutorial 6
### Apa yang telah saya pelajari hari ini
Pada tutorial ini, saya mempelajari konsep dasar mengenai penggunaan JMeter dan JConsole dalam konteks pengujian performa aplikasi. JMeter memungkinkan saya untuk melakukan simulasi beban pada server dengan mengatur jumlah thread, ramp-up period, dan jenis permintaan yang akan diuji. Dalam tutorial ini, saya diajarkan cara membuat beberapa request HTTP seperti Add Proyek, Get Proyek, Update Proyek, dan Search Proyek by Nama, serta bagaimana mengonfigurasinya agar dapat memenuhi kebutuhan pengujian. Selain itu, penggunaan JSON Extractor dan Assertions juga diajarkan untuk memastikan data yang dihasilkan sesuai dengan ekspektasi yang diinginkan. Melalui JMeter, saya bisa menganalisis hasil pengujian seperti waktu respons, throughput, dan distribusi beban melalui Summary Report, View Result Tree, Graph Result, dan Assertion Result.

Selain itu, saya juga mempelajari penggunaan JConsole untuk memantau kinerja aplikasi secara langsung, terutama dalam hal penggunaan memori, jumlah thread, kelas yang dimuat, dan penggunaan CPU. Dalam tutorial ini, saya belajar bagaimana mengamati perubahan yang terjadi pada grafik JConsole saat pengujian performa berlangsung. Dengan memahami data yang ditampilkan, saya dapat memperoleh informasi penting mengenai batas-batas kapasitas sistem dan potensi bottleneck yang mungkin muncul ketika aplikasi berada di bawah beban tinggi. Kesimpulannya, dengan memanfaatkan JMeter untuk load testing dan JConsole untuk performance monitoring, saya mendapatkan pemahaman yang lebih mendalam tentang pentingnya pengujian performa untuk memastikan aplikasi dapat berfungsi dengan baik di lingkungan produksi.

### PERTANYAAN

1. Perhatikan apa yang terjadi pada file index.html pada branch feat/tutorial-6-advancedgit-1. Apa yang terjadi setelah git cherry-pick dilakukan? Apakah kita bisa melakukan cherrypick tanpa harus melakukan commit?

Jawaban:
File index.html mengalami perubahan sesuai pada commit "tut6: add head to html". Setelah perintah git cherry-pick dilakukan pada branch feat/tutorial-6-advancedgit-1, commit tertentu dari branch tut6-for-cherrypick berhasil diterapkan pada branch yang sedang aktif tanpa harus mengambil seluruh riwayat commit dari branch lain. Git cherry-pick memungkinkan kita untuk mengambil commit tertentu dari branch lain dan memasukkannya ke dalam branch yang sedang kita kerjakan. Proses ini bisa dilakukan tanpa harus melakukan commit kembali, karena commit yang dipilih sudah diterapkan secara langsung di branch aktif.

2. Apa yang menjadi penyebab dari CONFLICT tersebut?

Jawaban:
Karena pada commit "tut6: add body at feat/tutorial-6-advancedgit-1" berbeda isi kontennya dengan commit "tut6: add body at tut6-for-merge". Git tidak bisa secara otomatis menentukan perubahan mana yang harus dipertahankan sehingga kita harus melakukan resolve conflict secara manual.

3. Jelaskan perbedaan dari "rebase –continue", "rebase –skip", dan "rebase –abort"!

Jawaban:
- git rebase --continue digunakan untuk melanjutkan proses rebase setelah kita menyelesaikan konflik pada commit yang sedang di-rebase.
- git rebase --skip digunakan untuk melewati commit tertentu dalam proses rebase apabila commit tersebut tidak ingin kita sertakan.
- git rebase --abort digunakan untuk membatalkan seluruh proses rebase dan mengembalikan branch ke kondisi sebelum rebase dimulai.

4. Apa perbedaan Git Merge dengan Git Rebase? Buatlah/carilah ilustrasi yang dapat menggambarkan perbedaanya! Anda bisa menggunakan commit history (git log –oneline) Anda setelah melakukan rebase.

Jawaban:
git log --oneline:
```
55c0e4d (HEAD -> rebase-2) tut6: add 2.txt file
06eaac0 tut6: solve rebase.txt conflict
dfbe569 (rebase-1) tut6: add 1.txt file
8d8cd6f tut6: add rebase file on rebase-1
16f00f2 (feat/tutorial-6-advancedgit-1) Merge branch 'tut6-for-merge' into feat/tutorial-6-advancedgit-1
a4a617f (tut6-for-merge) tut6: add body at tut6-for-merge
f4e7742 tut6: add body at feat/tutorial-6-advancedgit-1
f9a6c2a tut6: add footer to html
863bd75 tut6: add head to html
```

Pada hasil git log --oneline di atas, commit 16f00f2, terdapat proses merge antara branch tut6-for-merge dengan branch feat/tutorial-6-advancedgit-1. Ketika menggunakan Git Merge, Git akan menciptakan commit baru yang disebut commit merge. Commit ini menggabungkan perubahan dari kedua branch yang terlibat, yaitu branch asal (feat/tutorial-6-advancedgit-1) dan branch yang akan digabungkan (tut6-for-merge). Dengan metode merge, riwayat commit akan terlihat bercabang, di mana kedua branch tetap mempertahankan history commit masing-masing. Hal ini membuat riwayat commit tampak bercabang, menyerupai pohon dengan percabangan.

Di sisi lain, commit 55c0e4d dan 06eaac0 menunjukkan hasil dari Git Rebase. Dalam proses rebase, commit dari branch rebase-2 (commit terakhir tut6: add 2.txt file) ditempatkan ulang di atas commit terakhir dari branch rebase-1 (dfbe569 tut6: add 1.txt file). Rebase menyusun ulang riwayat commit sehingga semua commit dari branch rebase-2 ditempatkan di atas branch rebase-1, menciptakan riwayat yang linier dan teratur. Berbeda dengan merge, rebase tidak menciptakan commit gabungan, melainkan memindahkan seluruh commit branch yang di-rebase di atas commit branch target, seolah-olah branch tersebut dimulai dari commit terakhir di branch target. Hasil akhirnya, riwayat commit terlihat lebih rapi dan linier tanpa adanya percabangan, tetapi mengubah urutan asli dari commit tersebut.

Dengan kata lain, Git Merge mempertahankan struktur bercabang, memungkinkan kita melihat setiap cabang dengan jelas, sedangkan Git Rebase menghasilkan riwayat yang linier dan rapi, namun menghilangkan cabang yang terlihat pada log.

5. Mengapa hal pada langkah no 4 bisa terjadi? Mengapa git stash menjadi solusinya?

Jawaban:
Karena ada perubahan yang belum di-commit. git stash menjadi solusi karena perintah ini memungkinkan kita untuk menyimpan perubahan yang belum di-commit ke dalam stash sehingga perubahan tersebut dapat dimuat kembali nanti tanpa perlu melakukan commit. Dengan demikian, kita bisa berpindah branch tanpa kehilangan perubahan yang sudah dilakukan.

6. Sebutkan dan jelaskan tiga tipe dari Git Reset!

Jawaban:
--soft
Mengembalikan commit terakhir tanpa mengubah staged atau working directory. Ini mengembalikan commit ke staging area, memungkinkan kita untuk melakukan commit ulang.
--mixed
Mengembalikan commit terakhir dan menghapus perubahan dari staging area, tetapi tetap meninggalkan perubahan pada working directory.
--hard
Mengembalikan commit terakhir dan menghapus semua perubahan di staged dan working directory, mengembalikan file ke kondisi commit yang di-reset.

7. Apa itu git revert? Apa perbedaannya dengan git reset?

Jawaban:
git revert adalah perintah yang digunakan untuk membuat commit baru yang membatalkan perubahan yang dilakukan oleh commit tertentu sebelumnya, tetapi tanpa mengubah riwayat commit yang sudah ada. Berbeda dengan git reset, yang menghapus commit dari riwayat, git revert mempertahankan riwayat commit dan menambahkan commit baru yang berfungsi sebagai pembatalan perubahan.

8. Buatlah grafik yang menggambarkan alur commit pada bagian Git Flow and Branching ini serta jelaskan! Grafik dapat berupa tulis tangan maupun menggunakan software.

Jawaban:
![alt text](manpromanpro/src/main/resources/static/image/git-flow-tut6.png)

Grafik git-flow di atas menunjukkan alur pengembangan proyek menggunakan beberapa branch, yaitu main (atau master), development, feature-a, dan feature-b. Awalnya, branch development dibuat dari main sebagai tempat utama pengembangan. Di development, dilakukan commit pertama yaitu tut6: add base.html yang menambahkan file base.html. Selanjutnya, dua branch fitur, yaitu feature-a dan feature-b, dibuat untuk mengembangkan fitur secara terpisah tanpa mengganggu branch utama.

Pada feature-a, dilakukan perubahan pertama berupa feat-a: edit base.html. Setelah selesai, feature-a digabungkan (merge) kembali ke development. Sementara itu, di branch feature-b, dilakukan perubahan yang juga mengedit base.html dengan commit feat-b: edit base.html. Ketika feature-b akan digabungkan ke development, terjadi konflik karena base.html telah diubah di feature-a dan digabungkan terlebih dahulu ke development. Konflik ini kemudian diselesaikan dan dicatat dengan commit feat: solved conflict base.html. Setelah semua perubahan dan penyelesaian konflik di branch development selesai, branch development akhirnya digabungkan kembali ke main sehingga semua perubahan dari feature-a dan feature-b kini terdapat pada main. Alur ini menunjukkan bagaimana branching dan merging dalam git digunakan untuk mengelola fitur dan konflik dalam pengembangan proyek secara kolaboratif.

9. Apa kegunaan dari langkah di atas?

Jawaban:
Langkah-langkah yang melibatkan pembuatan Test Plan, penamaan Thread Group, dan penambahan HTTP Header Manager dengan tipe konten “application/json” bertujuan untuk membangun struktur dasar pengujian pada JMeter. Thread Group menentukan jumlah pengguna virtual yang akan mensimulasikan permintaan ke server, sedangkan HTTP Header Manager berfungsi menambahkan header pada setiap permintaan agar server mengenali format data yang dikirim. Dalam hal ini, pengaturan "application/json" memastikan bahwa server tahu untuk mengharapkan data dalam format JSON, yang penting untuk menghindari kesalahan interpretasi data selama pengujian.

10. Apa itu JSON Extractor? Sebutkan semua kegunaannya di Test Plan ini!
HINT: Lanjut ke langkah-langkah berikutnya untuk mengetahui jawabannya.

Jawaban:
JSON Extractor adalah komponen di JMeter yang digunakan untuk mengekstrak nilai tertentu dari respons JSON yang dikembalikan oleh server. Pada Test Plan ini, JSON Extractor digunakan untuk mengambil nilai idProyek dari respons API setelah menambah proyek baru. Hal ini penting karena idProyek yang diekstrak akan digunakan dalam request API berikutnya, seperti Get Proyek dan Update Proyek, untuk mendapatkan instance proyek yang dituju. Dengan demikian, JSON Extractor memungkinkan alur pengujian yang dinamis, di mana nilai yang diekstrak dari respons sebelumnya dapat digunakan dalam permintaan berikutnya.

11. Apa itu Assertions dalam JMeter? Sebutkan contoh 3 Assertions dan kegunaannya!

Jawaban:
Assertions dalam JMeter adalah komponen yang digunakan untuk memverifikasi apakah respons dari server sesuai dengan harapan atau tidak. Contoh Assertion adalah yang pertama, Response Assertion ang berfungsi untuk memeriksa apakah respons mengandung teks atau nilai tertentu. Ini berguna untuk memastikan bahwa respons mengandung data yang diharapkan. Kedua, Duration Assertion yang berfungsi untuk memeriksa apakah waktu respons berada di bawah batas waktu tertentu, sehingga bisa digunakan untuk mengukur kinerja respons. Ketiga, Size Assertion yang berfungsi untuk memastikan ukuran respons berada dalam rentang tertentu, yang berguna untuk memastikan bahwa respons tidak terlalu besar atau kecil. Pada kasus Test Plan ini, Assertions digunakan untuk memverifikasi elemen-elemen penting dalam respons JSON, seperti id dan nama proyek, untuk memastikan bahwa proyek yang di-update memiliki nilai yang sesuai.

12. Apa itu Number of Threads dan Ramp-up Period? Apa hubungan antar keduanya?

Jawaban:
Number of Threads dan Ramp-up Period adalah pengaturan dalam Thread Group di JMeter yang menentukan cara pengguna virtual mengirimkan permintaan ke server. Number of Threads menunjukkan jumlah pengguna virtual atau permintaan yang ingin disimulasikan, sedangkan Ramp-up Period adalah waktu yang dibutuhkan untuk mengaktifkan semua pengguna tersebut. Hubungan antara keduanya adalah bahwa Ramp-up Period menentukan kecepatan pengguna diaktifkan. Misalnya, jika ada 100 Threads dan Ramp-up Period adalah 10 detik, maka JMeter akan mengaktifkan 10 pengguna per detik. Ini berguna untuk menghindari lonjakan permintaan secara tiba-tiba yang dapat membebani server di awal pengujian.

13. Gunakan angka 1000 untuk Number of Threads dan 100 untuk Ramp-up period. Jalankan Test Plan dengan konfigurasi tersebut. Kemudian, perhatikan Summary Report, View Result Tree, Graph Result, dan Assertion Result. Buatlah penjelasan minimal 2 paragraf untuk menjelaskan temuan menarik kalian terhadap hasil-hasil tersebut. Sertakan screenshot dari keempat result tersebut. Sertakan juga info mengenai prosesor, RAM, dan penggunaan hardisk HDD atau SSD dari perangkat Anda. (Jika perangkat Anda tidak kuat dengan angka konfigurasi tersebut, silakan turunkan angkanya).

Jawaban:
- View Result Tree:
![alt text](manpromanpro/src/main/resources/static/image/view-result-tree.png)

- Summary Report
![alt text](manpromanpro/src/main/resources/static/image/summary-report.png)

- Assertion Results
![alt text](manpromanpro/src/main/resources/static/image/assertion-results.png)

- Graph Results
![alt text](manpromanpro/src/main/resources/static/image/graph-results.png)

Dari hasil screenshot, terdapat beberapa temuan menarik yang dapat dilihat melalui Summary Report, View Results Tree, Graph Results, dan Assertion Results. Pada Summary Report, terlihat informasi terkait rata-rata waktu respons, minimum, maksimum, dan standar deviasi dari setiap permintaan. Dari data ini, kita dapat melihat perbedaan waktu yang signifikan antara permintaan dengan beban ringan dan berat, yang menunjukkan seberapa cepat atau lambat sistem merespons ketika jumlah permintaan meningkat. Informasi ini sangat penting dalam mengevaluasi performa keseluruhan sistem, terutama saat menghadapi beban besar. Selain itu, melalui kolom Error %, kita dapat melihat persentase kegagalan dari setiap permintaan, yang memberi gambaran mengenai kestabilan sistem di bawah beban tertentu.

Sementara itu, Graph Results memberikan tampilan visual dari waktu respons, throughput, dan deviasi selama pengujian. Dari grafik ini, kita bisa melihat bagaimana kinerja sistem berubah seiring dengan waktu atau peningkatan jumlah thread yang aktif. Grafik tersebut menunjukkan pola stabil atau lonjakan yang mengindikasikan kemungkinan bottleneck dalam sistem. View Results Tree membantu untuk melihat lebih detail setiap respons yang diterima, baik sukses maupun gagal, dan dapat digunakan untuk debugging jika terjadi kesalahan pada permintaan. Terakhir, Assertion Results memberikan informasi tentang validasi respons, yang memastikan bahwa data yang diterima sesuai dengan yang diharapkan. Hasil assertion ini membantu memastikan integritas data dan menghindari anomali yang mungkin terjadi akibat masalah performa sistem. Secara keseluruhan, kombinasi hasil dari laporan ini sangat membantu dalam menganalisis performa sistem dan mengidentifikasi area yang perlu ditingkatkan.

- CPU
![alt text](manpromanpro/src/main/resources/static/image/cpu.png)

- RAM
![alt text](manpromanpro/src/main/resources/static/image/memory.png)

- HDD
![alt text](manpromanpro/src/main/resources/static/image/hdd.png)

- SSD
![alt text](manpromanpro/src/main/resources/static/image/ssd.png)

14. Sembari menjalankan Test Plan, perhatikan pergerakan grafik pada JConsole. Buatlah penjelasan minimal 2 paragraf untuk menjelaskan temuan menarik kalian terhadap hasil-hasil tersebut. Sertakan screenshot dari grafik-grafik tersebut.

Jawaban:
![alt text](manpromanpro/src/main/resources/static/image/grafik-jconsole.png)

Dari hasil screenshot JConsole yang aku lakukan, terdapat beberapa temuan menarik terkait penggunaan memori, thread, dan CPU saat aplikasi berjalan. Pada grafik Heap Memory Usage, terlihat adanya peningkatan tajam pada penggunaan memori saat aplikasi menerima beban uji yang berat. Hal ini menunjukkan bahwa sistem memerlukan alokasi memori yang lebih besar untuk menangani permintaan yang tinggi. Peningkatan signifikan dalam penggunaan memori ini dapat mengindikasikan adanya potensi risiko memory leak atau ketidakmampuan sistem untuk mengelola memori secara efisien jika dibiarkan terus meningkat tanpa kendali.

Selain itu, grafik Threads menunjukkan peningkatan live thread yang cukup signifikan pada beberapa waktu selama pengujian. Hal ini menunjukkan bahwa aplikasi sedang menangani banyak permintaan secara bersamaan, yang merupakan ciri khas dari uji performa dengan beban tinggi. Namun, jumlah thread yang tinggi ini juga dapat membebani sistem, terutama jika tidak dikelola dengan baik, dan bisa menyebabkan thread contention atau bahkan crash jika melebihi kapasitas. Grafik CPU Usage memperlihatkan fluktuasi dalam penggunaan CPU, yang menunjukkan bahwa beban pengujian mempengaruhi penggunaan prosesor, meskipun secara keseluruhan masih dalam batas yang terkendali. Hasil ini menunjukkan pentingnya optimisasi performa dan manajemen sumber daya dalam menghadapi beban tinggi untuk menjaga stabilitas aplikasi.

15. Apa itu Load Testing? Buatlah kesimpulan dari pengerjaan tutorial JMeter & JConsole ini.

Jawaban:
Load Testing adalah metode pengujian performa aplikasi yang dilakukan untuk mengukur bagaimana aplikasi atau sistem menangani jumlah beban atau lalu lintas pengguna yang tinggi. Melalui pengujian ini, kita dapat menentukan batas kemampuan sistem serta menilai stabilitas dan keandalannya dalam menangani permintaan yang bertambah besar. Hal ini penting untuk memastikan bahwa sistem mampu melayani permintaan pengguna dengan lancar tanpa adanya gangguan atau penurunan kinerja yang signifikan saat beban penggunaan meningkat.

Kesimpulan dari pengerjaan tutorial JMeter dan JConsole adalah bahwa kedua alat ini memberikan wawasan yang mendalam mengenai performa sistem dalam kondisi beban tertentu. Dengan JMeter, kita dapat membuat dan menjalankan skenario Load Testing untuk mensimulasikan berbagai beban pengguna secara otomatis, serta mendapatkan hasil kinerja dari berbagai metrik seperti throughput, waktu respons, dan tingkat kesalahan. JConsole, di sisi lain, berfungsi untuk memantau kinerja sistem saat pengujian berlangsung, memberikan informasi mengenai penggunaan CPU, memori, dan thread. Melalui kedua alat ini, kita dapat mendeteksi titik lemah dari sistem serta mengidentifikasi area yang memerlukan optimalisasi untuk meningkatkan performa keseluruhan.


### Apa yang belum saya pahami
- Saya masih bingung apa itu grafik loaded yang ada pada JConsole (grafik di ujung kiri bawah).

## Tutorial 7
### Apa yang telah saya pelajari hari ini
Dalam mengerjakan Tutorial 7 ini, saya mempelajari dasar-dasar pengembangan aplikasi frontend menggunakan Vue.js, khususnya dalam mengimplementasikan fitur CRUD (Create, Read, Update, Delete) melalui integrasi dengan Vue Router dan Pinia untuk state management. Saya juga belajar bagaimana menggunakan Tailwind CSS untuk mempercantik tampilan dengan gaya yang responsif dan modern. Selain itu, saya memahami pentingnya konfigurasi CORS pada Spring Boot agar aplikasi Vue.js dapat mengakses API secara lintas domain, serta bagaimana menyiapkan struktur folder yang rapi untuk menyimpan komponen, state, dan rute aplikasi. Pengalaman ini memberikan gambaran yang lebih mendalam tentang pengembangan aplikasi web yang interaktif dan user-friendly dengan teknologi modern.

### PERTANYAAN
1. Jelaskan apa saja maksud dari pilihan konfigurasi pada awal inisialisasi proyek vue!

Jawaban:
Pada saat inisialisasi proyek Vue menggunakan Vue CLI, terdapat beberapa pilihan konfigurasi yang dapat membantu dalam memulai proyek sesuai dengan kebutuhan. Pertama, terdapat Preset Default (recommended) yang mencakup alat-alat dasar seperti Babel dan ESLint. Pilihan ini merupakan titik awal standar yang cocok untuk sebagian besar proyek Vue, memberikan konfigurasi bawaan yang efisien dan siap pakai untuk berbagai kebutuhan umum sehingga memungkinkan langsung mulai mengembangkan aplikasi tanpa konfigurasi tambahan. Selanjutnya, terdapat pilihan Manually select features yang memberikan fleksibilitas untuk memilih fitur-fitur tertentu yang ingin disertakan dalam proyek. Beberapa fitur yang dapat dipilih meliputi TypeScript untuk dukungan penulisan kode dengan pemeriksaan tipe yang lebih kuat, Progressive Web App (PWA) Support yang menambahkan fitur untuk membuat aplikasi web progresif sehingga aplikasi Vue dapat diakses secara offline dan memberikan pengalaman layaknya aplikasi native, serta Router yang memungkinkan pengaturan perutean halaman dalam aplikasi dengan Vue Router, memudahkan navigasi antar halaman dalam aplikasi. Selain itu, terdapat Vuex untuk mengelola status atau state global aplikasi, CSS Pre-processors seperti Sass atau Less yang memungkinkan penulisan kode CSS yang lebih modular dan memiliki fitur tambahan dibandingkan dengan CSS standar, dan Linter / Formatter seperti ESLint atau Prettier untuk memastikan konsistensi dan kualitas kode dalam proyek.

Selain opsi di atas, Vue CLI juga menyediakan pilihan Use a preset, di mana konfigurasi proyek yang telah dibuat sebelumnya dapat disimpan sebagai preset untuk digunakan kembali di proyek mendatang, atau memilih preset yang dibuat oleh komunitas yang mungkin telah disesuaikan dengan kebutuhan tertentu. Setelah memilih fitur-fitur yang diinginkan, Vue CLI akan menghasilkan struktur proyek yang sesuai, lengkap dengan file konfigurasi dan dependensi yang diperlukan untuk menjalankan proyek berdasarkan preferensi yang telah ditentukan. Dengan pilihan konfigurasi ini, Vue CLI memberikan fleksibilitas tinggi kepada pengguna untuk memulai proyek Vue dengan setup yang sesuai kebutuhan, baik untuk proyek sederhana maupun aplikasi yang lebih kompleks.

Referensi:
https://cli.vuejs.org/guide/creating-a-project.html

2. Apa itu vite? apakah kita dapat menggunakan vue tanpa vite? Jelaskan!

Jawaban:
Vite adalah alat pengembangan yang dikembangkan oleh Evan You, pencipta Vue.js, dengan tujuan mempercepat proses pengembangan aplikasi web. Vite menggunakan esbuild untuk mengkompilasi kode secara instan saat dibutuhkan, sehingga setiap perubahan pada kode langsung terlihat di browser tanpa memuat ulang halaman. Pendekatan ini membuat proses pengembangan lebih cepat dan efisien, terutama pada proyek besar, karena mengurangi waktu tunggu dan mempercepat siklus pengembangan.

Meskipun Vite menawarkan keunggulan dalam kecepatan dan pengalaman pengembangan, Vue.js tetap bisa digunakan tanpa Vite. Sebelum adanya Vite, pengembang Vue.js umumnya menggunakan alat lain seperti Webpack atau Parcel, yang masih bisa digunakan hingga kini. Vue.js juga dapat dijalankan tanpa alat pengembangan khusus jika proyeknya sederhana. Vite adalah pilihan tambahan yang dapat meningkatkan produktivitas, tetapi tidak wajib untuk menggunakan Vue.js.

Referensi:
https://buildwithangga.com/tips/apa-itu-vite-dan-manfaatnya-pada-web-development

3. Jelaskan masing-masing fungsi dari assets, components, router, stores, dan view pada proyek aplikasi Vue JS!

Jawaban:

Pada proyek aplikasi Vue.js, terdapat beberapa folder penting yang berfungsi untuk mengorganisir berbagai elemen aplikasi secara terstruktur. Folder assets digunakan untuk menyimpan aset statis seperti gambar, font, dan file CSS. Aset-aset ini dapat diimpor ke dalam komponen atau file lain dalam proyek untuk mendukung tampilan dan fungsi antarmuka. Pengorganisasian aset dalam folder ini memudahkan akses dan manajemen file statis dalam skala proyek yang lebih besar.

Folder components adalah tempat untuk menyimpan komponen Vue yang dapat digunakan kembali. Komponen-komponen ini adalah bagian modular dari antarmuka pengguna, seperti tombol, formulir, header, dan elemen UI lainnya yang lebih kecil. Setiap komponen biasanya disimpan dalam file .vue yang memiliki struktur lengkap, termasuk template, script, dan gaya. Folder router berisi file konfigurasi untuk Vue Router, pustaka perutean resmi untuk Vue.js yang mengatur navigasi antar halaman atau komponen dalam aplikasi. File utama dalam folder ini biasanya adalah index.js atau router.js, yang berisi definisi rute dan komponen mana yang harus ditampilkan ketika suatu rute tertentu diakses.

Folder store berfungsi sebagai tempat menyimpan file terkait Vuex, pustaka manajemen status global untuk Vue.js. Dengan Vuex, status aplikasi dapat dikelola secara terpusat, yang mempermudah akses dan pengelolaan data yang dibutuhkan oleh beberapa komponen sekaligus. File utama seperti store.js atau index.js di dalam folder ini mendefinisikan elemen-elemen seperti status, mutasi, tindakan, dan getter untuk mengatur data secara efisien. Terakhir, folder views digunakan untuk menyimpan file .vue yang mewakili tampilan halaman utama dalam aplikasi. Tampilan ini biasanya merupakan kumpulan komponen yang lebih besar dan mewakili satu halaman penuh, berbeda dengan komponen yang lebih modular dan berfokus pada elemen UI yang lebih kecil.

Referensi:
https://cli.vuejs.org/guide/creating-a-project.html

4. Kenapa agar Vue JS dapat mengakses REST API yang ada pada Spring Boot, kalian harus menambahkan konfigurasi CORS terlebih dahulu?

Jawaban:
Agar Vue.js dapat mengakses REST API yang disediakan oleh Spring Boot, diperlukan konfigurasi CORS (Cross-Origin Resource Sharing) pada Spring Boot. CORS adalah mekanisme keamanan pada browser yang mengontrol akses permintaan HTTP antar domain yang berbeda. Tanpa konfigurasi ini, browser akan memblokir permintaan dari aplikasi Vue.js ke API Spring Boot jika keduanya berjalan di domain atau port yang berbeda, karena browser menganggap permintaan lintas-domain ini berpotensi berbahaya.

Konfigurasi CORS penting karena beberapa alasan. Pertama, dari sisi keamanan web, CORS membantu mencegah serangan seperti Cross-Site Scripting (XSS) dan Cross-Site Request Forgery (CSRF) dengan memastikan hanya sumber yang diizinkan yang dapat mengakses server. Kedua, selama pengembangan, frontend dan backend sering berjalan di domain atau port yang berbeda, misalnya localhost:8080 untuk backend dan localhost:5173 untuk frontend. Tanpa konfigurasi CORS, browser akan memblokir permintaan lintas-domain ini. Dengan konfigurasi CORS, aplikasi frontend dapat berkomunikasi dengan backend, memberikan pengalaman pengguna yang lancar.

Untuk mengaktifkan CORS pada Spring Boot, konfigurasi dapat dilakukan di kelas konfigurasi atau langsung di metode controller. Berikut adalah contoh sederhana yang menambahkan izin CORS untuk beberapa metode HTTP dari domain http://localhost:5173:

```
package apap.tutorial.manpromanpro;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:5173")
                        .allowedMethods("GET", "POST", "PUT", "DELETE")
                        .allowedHeaders("*")
                        .allowCredentials(true);
            }
        };
    }
}
```
Konfigurasi ini memungkinkan Vue.js untuk mengakses API di Spring Boot dengan aman, mendukung komunikasi lintas domain yang diperlukan selama pengembangan dan produksi.

Referensi:
https://docs.spring.io/spring-security/reference/

5. Jelaskan apa kegunaan interface pada typescript dan apa perbedaannya dengan types serta kapan harus menggunakan yang mana!

Jawaban:
Interface dalam TypeScript berfungsi untuk mendefinisikan bentuk atau struktur dari suatu objek. Dengan interface, struktur objek yang digunakan dalam kode akan menjadi lebih terprediksi dan konsisten, karena TypeScript akan memastikan bahwa objek tersebut memiliki properti dan tipe yang sesuai dengan definisi dalam interface. Misalnya, interface ProjectInterface di bawah ini mendefinisikan struktur dari objek proyek, yang mencakup properti seperti id, nama, status, tanggalMulai, dan lain-lain, serta objek developer dan listPekerja yang masing-masing menggunakan tipe lain yaitu DeveloperInterface dan PekerjaInterface[].

```
import type { PekerjaInterface } from '@/interfaces/pekerja.interface'
import type { DeveloperInterface } from '@/interfaces/developer.interface'

export interface ProjectInterface {
    id: string,
    nama: string,
    deskripsi: string,
    status: string,
    tanggalMulai: string,
    tanggalSelesai: string,
    createdAt: Date,
    updatedAt: Date,
    developer: DeveloperInterface,
    listPekerja: PekerjaInterface[]
}

export interface ProjectRequestInterface {
    nama: string,
    deskripsi: string,
    status: string,
    tanggalMulai: string,
    tanggalSelesai: string,
    developer: string,
}
```
Type di TypeScript juga bisa mendefinisikan tipe data, tetapi memiliki fleksibilitas yang lebih luas dibandingkan interface. Type dapat digunakan untuk mendefinisikan objek, union, intersection, dan berbagai kombinasi tipe lainnya. Misalnya, type memungkinkan penggabungan tipe atau union seperti Animal & Human, yang menggabungkan dua struktur objek. Perbedaan utama antara interface dan type terletak pada ekstensibilitas dan deklarasi penggabungan (declaration merging). Hanya interface yang mendukung deklarasi penggabungan, sehingga memudahkan penambahan properti pada interface yang sudah ada.

Dalam praktiknya, interface lebih disarankan untuk mendefinisikan bentuk objek yang akan digunakan dalam class atau objek yang mungkin akan diperluas (extended). Type lebih cocok untuk kasus-kasus yang memerlukan tipe data fleksibel, seperti union atau intersection. Namun, dalam banyak kasus, interface dan type dapat digunakan secara bergantian, dan pilihan penggunaannya lebih didasarkan pada kebutuhan spesifik dan struktur aplikasi yang sedang dibangun.

Referensi:
https://www.typescriptlang.org/docs/handbook/interfaces.html


### Apa yang belum saya pahami
- Saya masih belum terbiasa menggunakan framework Vue.js

## Tutorial 8
### Apa yang telah saya pelajari hari ini
Setelah mengikuti Tutorial 8, saya mempelajari konsep otentikasi dan otorisasi dalam pengembangan aplikasi berbasis Spring Boot. Saya memahami perbedaan antara otentikasi, yang memastikan pengguna memiliki akses ke sistem, dan otorisasi, yang mengatur hak akses pengguna berdasarkan perannya. Selain itu, saya belajar mengimplementasikan otentikasi menggunakan Spring Boot Starter Security dan mengamankan endpoint dengan JWT (Json Web Token). Saya juga memahami cara menyimpan password dalam bentuk hashed untuk meningkatkan keamanan data. Melalui tutorial ini, saya mampu membangun fitur login dan logout, mengelola role pengguna seperti Admin, Project Manager, dan Human Resource, serta memahami cara memvalidasi token JWT untuk melindungi API dari akses yang tidak sah. Pengalaman ini memperkaya pemahaman saya dalam membangun aplikasi yang aman dan terstruktur.

### PERTANYAAN

1. Apa perbedaan antara encryption dan hashing? Mana yang lebih baik untuk penyimpanan password?

Jawaban:
Perbedaan utama antara enkripsi dan hashing terletak pada tujuan dan sifat transformasi data. Enkripsi adalah proses mengubah data menjadi format yang hanya dapat dibaca kembali oleh pihak yang memiliki kunci dekripsi. Sebaliknya, hashing adalah proses mengubah data menjadi nilai unik tetap (hash) yang tidak dapat dibalik kembali ke data asli. Untuk penyimpanan kata sandi, hashing lebih disarankan karena sifatnya yang satu arah, sehingga bahkan jika hash dicuri, data asli tidak dapat direkonstruksi. Selain itu, penggunaan algoritma hashing yang aman seperti bcrypt atau Argon2 memberikan perlindungan tambahan dengan penambahan salt untuk mencegah serangan rainbow table.

2. Apa yang membuat spring meredirect pengguna ke /login ketika pertama kali membuka localhost:8080?

Jawaban:
Spring meredirect pengguna ke halaman login pertama kali saat membuka localhost:8080 karena konfigurasi default dari Spring Security. Framework ini secara otomatis mengamankan semua endpoint aplikasi dan mengharuskan pengguna untuk melakukan otentikasi sebelum mengakses sumber daya tertentu. Ketika pengguna belum terautentikasi, Spring Security akan mengarahkan mereka ke URL login yang telah dikonfigurasi, biasanya /login.

3. Kapan method loadUserByUsername ini dipanggil?
Jawaban:
Method loadUserByUsername dipanggil oleh Spring Security selama proses otentikasi, khususnya saat pengguna mencoba login dengan memberikan username dan password. Metode ini bertugas untuk mengambil data pengguna dari database berdasarkan username yang diberikan. Data tersebut kemudian dikonversi ke dalam bentuk objek UserDetails yang berisi informasi pengguna seperti username, password (yang sudah di-hash), dan otorisasi (role).

4. Apa makna dari anotasi order serta mengapa jwtFilterChain ada di order 1 dan webFilterChain ada di order 2?
Jawaban:
Anotasi @Order menentukan prioritas eksekusi filter dalam Spring Security. Filter dengan order lebih rendah (misalnya 1) akan dieksekusi lebih awal dibandingkan filter dengan order lebih tinggi (misalnya 2). Dalam kasus ini, jwtFilterChain diberi prioritas 1 untuk memastikan semua request dengan path /api/** divalidasi token JWT-nya sebelum dilanjutkan ke filter lain. Sementara itu, webFilterChain dengan order 2 menangani request non-API seperti halaman HTML

5. Apa fungsi digunakannya method exceptionHandling pada jwtFilterChain? Jelaskan untuk masing-masing exception yang ditangani, yaitu autheticationEntryPoint dan accessDeniedHandler
Jawaban:
Method exceptionHandling pada jwtFilterChain digunakan untuk mengatur penanganan berbagai jenis pengecualian yang mungkin terjadi saat validasi token JWT. Pengecualian authenticationEntryPoint menangani kasus ketika pengguna tidak terautentikasi (belum memiliki token atau token tidak valid) dengan memberikan respons seperti kode status HTTP 401 (Unauthorized). Sementara itu, accessDeniedHandler menangani situasi di mana pengguna terautentikasi tetapi tidak memiliki izin untuk mengakses sumber daya tertentu, dengan memberikan respons seperti kode status HTTP 403 (Forbidden).

### Apa yang belum saya pahami
- Saya mengalami trouble saat proses flutter run

## Tutorial 8
### Apa yang telah saya pelajari hari ini
Setelah mengikuti Tutorial 8, saya mempelajari konsep otentikasi dan otorisasi dalam pengembangan aplikasi berbasis Spring Boot. Saya memahami perbedaan antara otentikasi, yang memastikan pengguna memiliki akses ke sistem, dan otorisasi, yang mengatur hak akses pengguna berdasarkan perannya. Selain itu, saya belajar mengimplementasikan otentikasi menggunakan Spring Boot Starter Security dan mengamankan endpoint dengan JWT (Json Web Token). Saya juga memahami cara menyimpan password dalam bentuk hashed untuk meningkatkan keamanan data. Melalui tutorial ini, saya mampu membangun fitur login dan logout, mengelola role pengguna seperti Admin, Project Manager, dan Human Resource, serta memahami cara memvalidasi token JWT untuk melindungi API dari akses yang tidak sah. Pengalaman ini memperkaya pemahaman saya dalam membangun aplikasi yang aman dan terstruktur.

### PERTANYAAN

1. Jelaskan isi dari masing-masing field pada docker-compose.yml yang kamu gunakan!

Jawaban:
Pada file docker-compose.yml, terdapat beberapa field yang memiliki peran penting dalam menyusun konfigurasi untuk layanan-layanan Docker. Field version digunakan untuk menentukan versi sintaksis Docker Compose yang diterapkan, sehingga memastikan bahwa konfigurasi tersebut kompatibel dan mendukung fitur-fitur tertentu. Field services berfungsi untuk mendefinisikan berbagai layanan atau container yang akan dijalankan, seperti RomanConverter, ManproManpro, dan database. Setiap layanan ini dilengkapi dengan konfigurasi tersendiri, seperti image yang dipilih, pengaturan ports untuk pemetaan port, environment variables untuk pengaturan konfigurasi lingkungan, dan volumes untuk memastikan data tetap terjaga. Sedangkan field networks digunakan untuk mengatur jaringan yang menghubungkan antar container, yang memungkinkan komunikasi antar layanan berjalan dengan aman dan terisolasi.

2. Apakah satu file Dockerfile bisa digunakan untuk melakukan build image dan container lebih dari satu service (Contohnya: satu file Dockerfile bisa melakukan build image dan container untuk ManproManpro dan RomanConverter) ? Berikan pendapatmu!

Jawaban:
Secara umum, tidak disarankan untuk menggunakan satu Dockerfile untuk membangun image dan container untuk beberapa layanan sekaligus. Setiap layanan dalam arsitektur microservices biasanya memiliki kebutuhan dan dependensi yang berbeda, seperti konfigurasi lingkungan dan base image yang digunakan. Dengan memisahkan Dockerfile untuk setiap layanan, kamu dapat menyesuaikan konfigurasi setiap layanan sesuai kebutuhannya, serta menjaga fleksibilitas dalam pengembangan dan pemeliharaan.

Penggunaan Dockerfile terpisah juga memudahkan dalam penskalaan layanan secara independen dan mempercepat proses debugging dan deployment. Pendekatan ini mendukung prinsip modularitas dan scalability dalam arsitektur microservices, serta meningkatkan efektivitas pengelolaan layanan melalui Docker Compose. Sebaliknya, satu Dockerfile untuk beberapa layanan akan menambah kompleksitas, mengurangi fleksibilitas, dan sulit dikelola ketika ada perubahan spesifik pada masing-masing layanan.

3. Perhatikan konfigurasi untuk service ManproManpro pada Docker Compose, kamu mungkin sadar bahwa kamu menambahkan environment variable yang key-value mirip seperti pada .env, dalam hal ini jika kamu menambahkan environment pada Docker Compose dan .env dengan variable key sama namun value nya berbeda, maka value manakah yang akan digunakan? Berikan pendapatmu!

Jawaban:
Jika terdapat environment variable dengan kunci yang sama di dalam Docker Compose dan file .env, maka nilai yang digunakan adalah nilai yang didefinisikan dalam Docker Compose. Docker Compose memiliki prioritas lebih tinggi, sehingga akan menimpa nilai yang ada di file .env. Mekanisme ini memungkinkan pengembang untuk menyesuaikan konfigurasi lingkungan secara dinamis, terutama saat melakukan deployment atau pengujian, tanpa perlu mengubah file .env yang sering digunakan sebagai konfigurasi default di lingkungan lokal atau pengembangan.

Penting untuk diketahui bahwa Docker Compose membaca environment variable baik dari file .env maupun langsung dari konfigurasi di dalam file docker-compose.yml. Jika suatu variabel tidak ditemukan di docker-compose.yml, Docker Compose akan mencoba mencari nilai tersebut di dalam file .env. Ini memberi fleksibilitas dalam mengelola konfigurasi di berbagai lingkungan, memisahkan pengaturan default dan pengaturan yang lebih spesifik untuk setiap tahap deploy (misalnya, staging atau production).

4. Melanjutkan pertanyaan 2, pada value environment variable DATABASE_URL_DEV dan ROMAN_API_URL kamu mengubah alamat IP menjadi nama service, berikan pendapatmu mengapa kamu perlu mengubah menjadi nama service dan kapan kamu bisa menggunakan nama service sebagai pengganti alamat IP?

Jawaban:
Mengubah alamat IP menjadi nama service dalam konteks Docker Compose memudahkan komunikasi antar container dalam satu jaringan Docker. Dengan menggunakan nama service, Docker secara otomatis mengonfigurasi DNS internal untuk memetakan nama tersebut ke alamat IP yang relevan, sehingga memungkinkan container-container yang berada dalam satu jaringan untuk saling berkomunikasi tanpa perlu mengetahui alamat IP secara eksplisit. Ini sangat berguna dalam arsitektur microservices di mana banyak layanan saling berinteraksi, memungkinkan pengelolaan yang lebih dinamis.

Nama service dapat digunakan sebagai pengganti alamat IP saat kontainer-kontainer berada dalam satu jaringan Docker yang sama, karena jaringan internal Docker mengatasi resolusi nama tersebut. Keuntungannya adalah nama service tetap konsisten meskipun alamat IP kontainer berubah setiap kali kontainer tersebut dijalankan. Hal ini meningkatkan portabilitas dan fleksibilitas aplikasi, terutama dalam konteks pengembangan dan deployment, di mana perubahan alamat IP tidak lagi menjadi masalah yang harus dihadapi pengembang.

5. Sertakan screenshot container yang sedang berjalan (versi gui atau cli, pilih salah satu). Apa itu docker images, docker container, docker network dan docker volume?

Jawaban:
![alt text](readmeimage/tut-9-no5.png)
![alt text](image.png)

Docker images adalah template read-only yang berisi instruksi untuk membangun Docker container. Image ini seperti cetakan yang menggambarkan bagaimana sebuah aplikasi dan dependensinya harus dikemas dan dijalankan. Docker container adalah instance yang berjalan dari image tersebut, di mana setiap kontainer merupakan lingkungan terisolasi yang menjalankan aplikasi dengan seluruh dependensinya, serta berfungsi sebagai unit eksekusi dalam Docker.

Docker network memungkinkan kontainer untuk saling berkomunikasi dalam jaringan yang aman dan terstruktur, baik antar kontainer dalam satu aplikasi maupun dengan jaringan eksternal. Hal ini mempermudah pengaturan koneksi antar layanan di dalam arsitektur microservices. 

Sementara itu, Docker volume digunakan untuk menyimpan data secara terpisah dari kontainer, memastikan data tetap ada meskipun kontainer dihapus atau diperbarui. Dengan volume, manajemen data menjadi lebih fleksibel dan memungkinkan persistensi data untuk aplikasi yang memerlukan penyimpanan jangka panjang.

6. Apa perbedaan command “docker compose up” dengan “docker compose build”? Dan mengapa saat kamu menjalankan command “docker compose down” image yang sudah kita build atau pull masih tersimpan pada device kamu?

Jawaban:
Perintah docker compose up digunakan untuk membangun dan menjalankan kontainer berdasarkan konfigurasi di docker-compose.yml. Secara otomatis, jika image yang diperlukan belum ada, Docker Compose akan membangun image terlebih dahulu sebelum menjalankan kontainer. Sedangkan perintah docker compose build hanya berfokus pada proses pembuatan atau pembaruan image tanpa menjalankan kontainer. Ini berguna jika hanya perlu memperbarui image, misalnya setelah melakukan perubahan pada Dockerfile atau konfigurasi layanan.

Ketika menjalankan docker compose down, image yang telah dibangun tetap tersimpan karena perintah ini hanya menghentikan dan menghapus kontainer yang sedang berjalan, bukan image atau volume yang digunakan. Desain ini sengaja dibuat agar image yang sudah ada dapat digunakan kembali pada eksekusi berikutnya, sehingga menghemat waktu dan sumber daya komputasi. Dengan cara ini, pengembang tidak perlu membangun ulang image setiap kali menjalankan kembali docker compose up setelah docker compose down.

8. Apa fungsi dari SSH keys yang Anda buat dengan menggunakan ssh-keygen? Apa perbedaan antara file ~/.ssh/deployer_apap.pub dan ~/.ssh/deployer_apap ?

Jawaban:
SSH keys yang dibuat dengan ssh-keygen berfungsi untuk menyediakan metode otentikasi yang lebih aman antara klien dan server tanpa memerlukan kata sandi. Proses ini menggunakan pasangan kunci publik dan kunci privat untuk memastikan bahwa komunikasi antara klien dan server terenkripsi dan hanya dapat diakses oleh pihak yang sah.

File ~/.ssh/deployer_apap.pub adalah kunci publik yang dapat dibagikan dengan server atau layanan yang ingin diakses. Kunci publik digunakan untuk mengenkripsi data yang hanya bisa didekripsi oleh kunci privat yang sesuai. Sedangkan file ~/.ssh/deployer_apap adalah kunci privat yang bersifat rahasia dan harus disimpan dengan sangat aman. Kunci privat digunakan untuk mendekripsi data yang telah dienkripsi menggunakan kunci publik. Pasangan kunci publik dan privat ini memungkinkan autentikasi yang aman, di mana hanya pemilik kunci privat yang dapat mengakses layanan yang mengenali kunci publiknya, tanpa perlu menukar kata sandi setiap kali terhubung.

9. Mengapa kamu perlu mendefinisikan variabel? Apakah boleh kamu memasukkan secara langsung value yang sifatnya secret langsung ke .gitlab-ci.yml tanpa kamu assign dulu ke variabel?

Jawaban:
Mendefinisikan variabel dalam konteks CI/CD sangat penting untuk menjaga keamanan dan fleksibilitas pengelolaan aplikasi. Dengan menggunakan variabel, kita bisa menghindari penyimpanan informasi sensitif seperti kredensial atau kunci rahasia langsung dalam kode sumber, yang dapat meningkatkan potensi kebocoran data atau penyalahgunaan informasi. Hal ini juga mempermudah pengelolaan konfigurasi aplikasi di berbagai lingkungan tanpa harus mengubah kode.

Tidak disarankan untuk memasukkan value secret secara langsung ke dalam file .gitlab-ci.yml, karena hal ini akan membahayakan keamanan sistem. Jika value rahasia diletakkan di file tersebut, informasi sensitif dapat terlihat oleh siapa saja yang memiliki akses ke repositori, bahkan jika repositori tersebut bersifat privat. Sebaiknya, gunakan fitur variabel lingkungan yang disediakan oleh CI/CD platform, seperti GitLab CI/CD variables, untuk menyimpan data sensitif dengan aman. Dengan cara ini, data sensitif dapat dipisahkan dari kode sumber, menjaga keamanan dan mematuhi praktik terbaik dalam pengelolaan konfigurasi dan data.

10. Apa perbedaan pipeline, stage, dan job?

Jawaban:
Dalam konteks CI/CD, pipeline adalah proses otomatisasi yang mencakup serangkaian langkah yang dilakukan dari awal hingga akhir, mulai dari pengujian hingga deployment. Pipeline ini mencakup seluruh siklus hidup aplikasi, memastikan bahwa setiap tahap berjalan secara otomatis dan konsisten.

Stage adalah tahapan logis yang mengelompokkan beberapa job terkait dalam pipeline, seperti tahap build, test, dan deploy. Setiap stage berfungsi untuk mengorganisir proses dalam kategori yang jelas. 

Sementara itu, job adalah unit kerja spesifik yang dijalankan dalam sebuah stage, seperti kompilasi kode, menjalankan pengujian, atau membangun image Docker. 

Secara hierarkis, pipeline terdiri dari beberapa stage, dan setiap stage bisa berisi satu atau lebih job yang dieksekusi secara berurutan atau paralel, tergantung pada pengaturan konfigurasi.

11. Jelaskan masing-masing stage beserta job yang dikerjakan pada CI/CD yang telah kamu definisikan!

Jawaban:
Dalam konfigurasi CI/CD tersebut, terdapat beberapa stage yang memiliki peran khusus dalam alur otomatisasi pengembangan. Stage build berfokus pada kompilasi dan persiapan artifact aplikasi. Pada stage ini, terdapat job yang membangun file JAR untuk aplikasi RomanConverter dan ManproManpro menggunakan Gradle. Proses ini memastikan bahwa aplikasi siap untuk diuji dan didistribusikan.

Stage test bertugas untuk menjalankan pengujian otomatis pada aplikasi, meskipun dalam tutorial ini pengujian tersebut di-skip. Stage deploy bertanggung jawab untuk mendistribusikan aplikasi yang sudah siap, dengan job yang mencakup pembuatan dan pengunggahan Docker image ke registry, serta melakukan deployment ke server menggunakan Docker Compose. Setiap stage memiliki tujuan untuk memastikan kualitas perangkat lunak melalui build dan pengujian yang tepat, serta mempermudah distribusi dengan melakukan deployment secara otomatis ke server yang dituju.

12. Apa itu docker registry? Apakah kamu bisa me-push docker image selain ke docker registry (misalnya google container registry)?

Jawaban:
Docker registry adalah layanan penyimpanan yang terstruktur untuk menyimpan, mengelola, dan mendistribusikan Docker image. Registry berfungsi seperti repositori kode, memungkinkan tim pengembang untuk berbagi, mengelola versi, dan memanage image Docker secara terpusat. Ini membuat proses distribusi dan kolaborasi antar tim pengembang menjadi lebih efisien dan terorganisir.

Meskipun Docker registry adalah metode standar untuk menyimpan dan berbagi image, Docker image juga bisa dipush ke layanan penyimpanan lain, seperti Google Container Registry, Amazon Elastic Container Registry (ECR), atau Azure Container Registry. Setiap platform cloud ini menyediakan registry khusus dengan fitur-fitur dan integrasi yang disesuaikan dengan ekosistem masing-masing. Pemilihan registry ini tergantung pada kebutuhan spesifik terkait infrastruktur, keamanan, dan integrasi dengan layanan cloud yang digunakan dalam proyek.

13. Sertakan screenshot fullscreen saat Anda menampilkan list image dan container yang sudah kamu filter ketika sudah berhasil men-deploy aplikasi menggunakan CI/CD! 

Jawaban:

14. Sertakan screenshot fullscreen saat Anda mengakses apap-xxx.cs.ui.ac.id dan mengakses endpoint /roman/convert-roman/XXMMVI  ketika sudah berhasil men-deploy aplikasi menggunakan CI/CD! 

Jawaban:

15. Apakah saat kamu mengakses endpoint yang dilakukan pada pertanyaan 14 ini server bisa mengembalikan respons? Berikan alasan kamu mengapa fetch API masih bisa dilakukan meskipun service RomanConverter tidak di-expose secara publik?

Jawaban:

### Apa yang belum saya pahami
- 