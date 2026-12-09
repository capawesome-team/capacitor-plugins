## Created with Capacitor Create App

This app was created using [`@capacitor/create-app`](https://github.com/ionic-team/create-capacitor-app),
and comes with a very minimal shell for building an app.

### Running this example

To run the provided example, you can use `npm start` command.

```bash
npm start
```

The plugin is only available on **Android**. To test it, run the app on a device or an emulator with a Google Play system image:

```bash
npm run build
npx cap sync android
npx cap run android
```

The app creates the WebAuthn requests itself and does not verify the responses. In a real app, both are the job of your server.

See the [plugin documentation](../README.md) for more details.
