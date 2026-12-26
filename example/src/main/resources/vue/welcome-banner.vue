<template id="welcome-banner">
    <section class="card" v-if="message" role="note">
        <p style="margin: 0">{{ message }}</p>
    </section>
</template>

<script>
    app.component("welcome-banner", {
        template: "#welcome-banner",
        computed: {
            message() {
                return this.pluginData("welcome", "message");
            }
        }
    });
</script>
