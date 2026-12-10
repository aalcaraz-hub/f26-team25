<#import "layout.ftlh" as layout>
<@layout.page title="My Profile">
    <main class="container">
        <h1>My Profile</h1>
        <#if successMessage??>
            <p class="message">${successMessage}</p>
        </#if>
        <section class="card">
            <div class="profile-header">
                <div class="avatar">✿</div>
                <div>
                    <h2>${customer.name()}</h2>
                    <p>Customer Account</p>
                </div>
            </div>
            <h2>Manage Profile</h2>
            <form action="/profile" method="POST">
                <input type="hidden" name="customerId" value="${customer.id()}">
        
            <div class="form-group">
                <label for="name">Full Name</label>
                <input type="text" id="name" name="name" value="${customer.name()}">
            </div>
            <div class="form-group">
                <label for="phone">Phone Number</label>
                <input type="tel" id="phone" name="phoneNumber" value="${customer.phoneNumber()}">
            </div>
            <div class="form-group">
                <label for="email">Email</label>
                <input type="email" id="email" name="email" value="${customer.email()}">
            </div>
            <button class="save-button" type="submit" onclick="alert('Your profile has been saved!')">Save Changes</button>
        </form>
        </section>
        
        <section class="card">
            <h2>Upcoming Appointments</h2>
            <#if appointments?? && appointments?has_content>
                <#list appointments?filter(a -> a.status() == "BOOKED") as appointment>
                    <div class="appointment">
                        <h3>${appointment.providerName()!''}</h3>
                        <p><strong>Service: </strong>${appointment.beautyServiceName()!''}</p>
                        <p><strong>Date: </strong>${appointment.startTime()?datetime("yyyy-MM-dd'T'HH:mm")?string("MMMM d, yyyy")}</p>
                        <p><strong>Time: </strong>${appointment.startTime()?datetime("yyyy-MM-dd'T'HH:mm")?string("h:mm a")}</p>
                        <p><strong>Status: </strong>${appointment.status()!''}</p>
                        <p><strong>Location: </strong>${appointment.location()!''}</p>
                        <#if appointment.status() == "BOOKED">
                            <form action="/appointments/${appointment.id()}/cancel" method="POST" onsubmit="return confirm('Are you sure you want to cancel this appointment?');">
                                <button class="save-button" type="submit">Cancel Appointment</button>
                            </form>
                        </#if>
                    </div>
                </#list>
                <#else>
                    <p>No upcoming appointments.</p>
            </#if>
        </section>

        <section class="card">
            <h2>Past Appointments</h2>
            <#if appointments?? && appointments?has_content>
                <#list appointments?filter(a -> a.status() == "COMPLETED") as appointment>
                    <div class="appointment">
                        <h3>${appointment.providerName()!''}</h3>
                        <p><strong>Service: </strong>${appointment.beautyServiceName()!''}</p>
                        <p><strong>Date: </strong>${appointment.startTime()?datetime("yyyy-MM-dd'T'HH:mm")?string("MMMM d, yyyy")}</p>
                        <p><strong>Time: </strong>${appointment.startTime()?datetime("yyyy-MM-dd'T'HH:mm")?string("h:mm a")}</p>
                        <p><strong>Status: </strong>${appointment.status()!''}</p>
                        <p><strong>Location: </strong>${appointment.location()!''}</p>
                        <#if appointment.status() == "COMPLETED">
                            <form action="/appointments/${appointment.id()}/review" method="GET">
                                <button class="save-button" type="submit">Leave a Review</button>
                            </form>
                        </#if>
                    </div>
                </#list>
                <#else>
                    <p>No past appointments.</p>
            </#if>
        </section>
    </main>
</@layout.page>