<#import "layout.ftlh" as layout>
<@layout.page title="Heavenly Hair Studio">

    <main class="profile">
        <div class="profile-card">
            <div class="profile-header">
                <div class="profile-icon">♡</div>
                <h1>Glass Skin Spa</h1>
                <div class="rating"> ★ ★ ★ ★ ★ 4.8</div>
                <p class="location">Greensboro, NC</p>  
        </div>
            <div class="section">
                <h2>About</h2>
                <p>Glass Skin Spa is a serene skincare studio focused on helping every client to achieve healthy, radiant, glowing skin. Our professional estheticians offer personalized services with treatments tailored to each individual's needs and beauty. Our studio is a welcoming space for all to relax, refresh, and leave embracing your skin.</p>
            </div>
             <div class="section">
                <h2>Services</h2>
                <div class="service">
                    <div class="service-info">
                        <h3>Custom Facial</h3>
                        <p>Includes a double-cleanse and a custom facial tailored to your target skin-concerns and goals.</p>
                        </div>
                        <div class="price">$60</div>
                </div>
                <div class="service">
                    <div class="service-info">
                        <h3>Brow Wax</h3>
                        <p>Includes mapping and shaping of the brows.</p>
                        </div>
                        <div class="price">$30</div>
                </div>
                <div class="service">
                    <div class="service-info">
                        <h3>Arms & Legs Wax</h3>
                        <p>Includes complete hair removal from the arms and legs.</p>
                        </div>
                        <div class="price">$80</div>
                </div>
                <div class="service">
                    <div class="service-info">
                        <h3>Lash Extensions</h3>
                        <p>Includes cleansing of the natural lashes and individually placed extensions.</p><p>*Final price may vary depending on desired style*</p>
                        </div>
                        <div class="price">$85+</div>
                </div>
                <button class="book-button" onclick="window.location.href='/booking'">Book an Appointment</button>
            </div>
        </div>
    </main>
</@layout.page>