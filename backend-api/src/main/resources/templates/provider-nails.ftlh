<#import "layout.ftlh" as layout>
<@layout.page title="Heavenly Hair Studio">

    <main class="profile">
        <div class="profile-card">
            <div class="profile-header">
                <div class="profile-icon">᯽</div>
                <h1>Nail'd It Salon</h1>
                <div class="rating"> ★ ★ ★ ★ ☆ 4.3</div>
                <p class="location">Winston-Salem, NC</p>  
        </div>
            <div class="section">
                <h2>About</h2>
                <p>Nail'd It is a modern nail salon dedicated to creating personalized nail experiences for all our customers. Our skilled nail technicians offer a variety of services with extensive attention to detail to achieve polished, long-lasting results. We provide a comfortable and welcoming environment where clients can relax and leave feeling confident in their nails.</p>
            </div>
             <div class="section">
                <h2>Services</h2>
                <div class="service">
                    <div class="service-info">
                        <h3>Gel Manicure</h3>
                        <p>Includes cuticle-care, shaping of the nails, gel polish, and a relaxing hand massage.</p>
                        </div>
                        <div class="price">$40</div>
                </div>
                <div class="service">
                    <div class="service-info">
                        <h3>Nail Extensions</h3>
                        <p>Includes cuticle-care, nail extensions, gel polish, and a relaxing hand massage.</p><p>*Final price may vary depending on desired designs*</p> 
                        </div>
                        <div class="price">$60+</div>
                </div>
                <div class="service">
                    <div class="service-info">
                        <h3>Basic Pedicure</h3>
                        <p>Includes cuticle-care, shaping of the nails, exfoliation, regular polish, and a brief massage.</p>
                        </div>
                        <div class="price">$55</div>
                </div>
                <div class="service">
                    <div class="service-info">
                        <h3>Deluxe Pedicure</h3>
                        <p>Includes cuticle-care, shaping of the nails, exfoliation, steam, hot towels, paraffin wax, regular polish, and an extended massage.</p> 
                        </div>
                        <div class="price">$70</div>
                </div>
                <button class="book-button" onclick="window.location.href='/booking'">Book an Appointment</button>
            </div>
        </div>
    </main>
</@layout.page>