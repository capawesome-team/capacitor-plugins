import type { PluginListenerHandle } from '@capacitor/core';

export interface InAppBrowserPlugin {
  /**
   * Clear the cache of the web view.
   *
   * Only available on Android and iOS.
   *
   * @since 0.1.0
   */
  clearCache(): Promise<void>;
  /**
   * Clear the cookies of the web view.
   *
   * Provide the `url` option to clear only the cookies of a specific URL.
   * Otherwise, all cookies are cleared.
   *
   * Only available on Android and iOS.
   *
   * @since 0.2.0
   */
  clearCookies(options?: ClearCookiesOptions): Promise<void>;
  /**
   * Close the currently open browser.
   *
   * This closes browsers opened with `openInWebView(...)` or
   * `openInSystemBrowser(...)`.
   *
   * Only available on Android and iOS.
   *
   * @since 0.1.0
   */
  close(): Promise<void>;
  /**
   * Execute a JavaScript script in the currently open web view.
   *
   * This method is only available for browsers opened with
   * `openInWebView(...)`.
   *
   * Only available on Android and iOS.
   *
   * @since 0.1.0
   */
  executeScript(options: ExecuteScriptOptions): Promise<ExecuteScriptResult>;
  /**
   * Get the cookies for a specific URL.
   *
   * On iOS, only cookies from the shared data store are returned. Cookies from
   * a web view opened with the `ISOLATED` data store mode are not included.
   *
   * Only available on Android and iOS.
   *
   * @since 0.1.0
   */
  getCookies(options: GetCookiesOptions): Promise<GetCookiesResult>;
  /**
   * Open a URL in the default browser app of the device.
   *
   * @since 0.1.0
   */
  openInExternalBrowser(options: OpenInExternalBrowserOptions): Promise<void>;
  /**
   * Open a URL in the system browser (Custom Tabs on Android,
   * `SFSafariViewController` on iOS).
   *
   * Only available on Android and iOS.
   *
   * @since 0.1.0
   */
  openInSystemBrowser(options: OpenInSystemBrowserOptions): Promise<void>;
  /**
   * Open a URL in an embedded web view with a native toolbar.
   *
   * Only available on Android and iOS.
   *
   * @since 0.1.0
   */
  openInWebView(options: OpenInWebViewOptions): Promise<void>;
  /**
   * Post a message to the currently open web view.
   *
   * The web page receives the message by listening for the
   * `capacitorInAppBrowserMessage` window event. The message data is
   * available in the `detail` property of the event.
   *
   * This method is only available for browsers opened with
   * `openInWebView(...)`.
   *
   * Only available on Android and iOS.
   *
   * @since 0.1.0
   */
  postMessage(options: PostMessageOptions): Promise<void>;
  /**
   * Show the web view if it was opened with `preload: true`.
   *
   * This method is only available for browsers opened with
   * `openInWebView(...)`.
   *
   * Only available on Android and iOS.
   *
   * @since 0.1.0
   */
  show(): Promise<void>;
  /**
   * Called when the browser is closed.
   *
   * Only available on Android and iOS.
   *
   * @since 0.1.0
   */
  addListener(
    eventName: 'browserClosed',
    listenerFunc: () => void,
  ): Promise<PluginListenerHandle>;
  /**
   * Called when the web page posts a message to the app using the injected
   * `window.CapacitorInAppBrowser.postMessage(...)` function.
   *
   * This event is only emitted for browsers opened with `openInWebView(...)`.
   *
   * Only available on Android and iOS.
   *
   * @since 0.1.0
   */
  addListener(
    eventName: 'browserMessageReceived',
    listenerFunc: (event: BrowserMessageReceivedEvent) => void,
  ): Promise<PluginListenerHandle>;
  /**
   * Called when a page navigation has been completed in the web view.
   *
   * This event is only emitted for browsers opened with `openInWebView(...)`.
   *
   * Only available on Android and iOS.
   *
   * @since 0.1.0
   */
  addListener(
    eventName: 'browserNavigationCompleted',
    listenerFunc: (event: BrowserNavigationCompletedEvent) => void,
  ): Promise<PluginListenerHandle>;
  /**
   * Called when the initial page of the browser has finished loading.
   *
   * On Android, this event is only emitted for browsers opened with
   * `openInWebView(...)`.
   *
   * Only available on Android and iOS.
   *
   * @since 0.1.0
   */
  addListener(
    eventName: 'browserPageLoaded',
    listenerFunc: () => void,
  ): Promise<PluginListenerHandle>;
  /**
   * Called when the current URL of the web view changes, e.g. when the user
   * navigates to a new page, a server redirect occurs, or a single-page
   * application updates the browser history.
   *
   * This event is also emitted for the initial URL and fires earlier than
   * `browserNavigationCompleted`.
   *
   * This event is only emitted for browsers opened with `openInWebView(...)`.
   *
   * Only available on Android and iOS.
   *
   * @since 0.1.0
   */
  addListener(
    eventName: 'browserUrlChanged',
    listenerFunc: (event: BrowserUrlChangedEvent) => void,
  ): Promise<PluginListenerHandle>;
  /**
   * Remove all listeners for this plugin.
   *
   * @since 0.1.0
   */
  removeAllListeners(): Promise<void>;
}

/**
 * @since 0.1.0
 */
export interface OpenInExternalBrowserOptions {
  /**
   * The URL to open in the external browser.
   *
   * @example 'https://capawesome.io'
   * @since 0.1.0
   */
  url: string;
}

/**
 * @since 0.1.0
 */
export interface OpenInSystemBrowserOptions {
  /**
   * Whether or not the reader mode should be entered if it is available for
   * the web page.
   *
   * Only available on iOS.
   *
   * @default false
   * @since 0.3.0
   */
  enterReaderMode?: boolean;
  /**
   * Whether or not the toolbar should be hidden when the user scrolls down
   * and shown when the user scrolls up.
   *
   * On iOS, the toolbar collapses instead of being hidden.
   *
   * @default false
   * @since 0.3.0
   */
  hideToolbarOnScroll?: boolean;
  /**
   * The style of the dismiss button in the toolbar.
   *
   * Only available on iOS.
   *
   * @default IosDismissButtonStyle.Done
   * @since 0.3.0
   */
  iosDismissButtonStyle?: IosDismissButtonStyle;
  /**
   * Whether or not the title of the web page should be shown in the toolbar.
   *
   * Only available on Android.
   *
   * @default false
   * @since 0.3.0
   */
  showTitle?: boolean;
  /**
   * The background color of the toolbar as a hex color code.
   *
   * This option has no effect on iOS 26 and later.
   *
   * @example '#008080'
   * @since 0.3.0
   */
  toolbarBackgroundColor?: string;
  /**
   * The URL to open in the system browser.
   *
   * @example 'https://capawesome.io'
   * @since 0.1.0
   */
  url: string;
}

/**
 * @since 0.1.0
 */
export interface OpenInWebViewOptions {
  /**
   * Whether or not the web view accepts third-party cookies.
   *
   * Only available on Android.
   *
   * @default false
   * @since 0.2.3
   */
  acceptThirdPartyCookies?: boolean;
  /**
   * Whether or not the web view bounces when scrolled past the edge of the
   * content.
   *
   * Only available on iOS.
   *
   * @default true
   * @since 0.3.0
   */
  allowOverscroll?: boolean;
  /**
   * Whether or not the user can zoom the web page.
   *
   * Only available on Android.
   *
   * @default false
   * @since 0.3.0
   */
  allowZoom?: boolean;
  /**
   * Whether or not the back button or the back gesture navigates back in the
   * web view's history before closing the web view.
   *
   * If `false`, the back button or the back gesture closes the web view
   * immediately.
   *
   * Only available on Android.
   *
   * @default true
   * @since 0.3.0
   */
  androidGoBackOnBackPress?: boolean;
  /**
   * The data store mode of the web view.
   *
   * On Android, this option is ignored. The web view always uses the
   * app-global (`SHARED`) data store.
   *
   * Only available on iOS.
   *
   * @default DataStoreMode.Shared
   * @since 0.3.0
   */
  dataStoreMode?: DataStoreMode;
  /**
   * Additional HTTP headers to send with the initial request.
   *
   * @since 0.1.0
   */
  headers?: { [key: string]: string };
  /**
   * Whether or not horizontal swipe gestures navigate back and forward in
   * the web view's history.
   *
   * Only available on iOS.
   *
   * @default false
   * @since 0.3.0
   */
  iosAllowBackForwardNavigationGestures?: boolean;
  /**
   * Whether or not media playback is paused while the app is in the
   * background.
   *
   * Only available on Android.
   *
   * @default true
   * @since 0.3.0
   */
  pauseMediaInBackground?: boolean;
  /**
   * Whether or not the web view loads the URL without being presented.
   *
   * If `true`, the web view stays hidden until `show()` is called. The
   * `browserPageLoaded` event is still emitted and `close()` can be called
   * while the web view is hidden.
   *
   * @default false
   * @since 0.3.0
   */
  preload?: boolean;
  /**
   * Whether or not media playback requires user action.
   *
   * @default false
   * @since 0.3.0
   */
  requireUserActionForMediaPlayback?: boolean;
  /**
   * Options for the toolbar of the web view.
   *
   * @since 0.1.0
   */
  toolbar?: WebViewToolbarOptions;
  /**
   * The URL to open in the web view.
   *
   * @example 'https://capawesome.io'
   * @since 0.1.0
   */
  url: string;
  /**
   * The custom user agent to use for the web view.
   *
   * @since 0.1.0
   */
  userAgent?: string;
}

/**
 * @since 0.1.0
 */
export interface WebViewToolbarOptions {
  /**
   * The background color of the toolbar as a hex color code.
   *
   * On iOS 26 and later, this replaces the Liquid Glass toolbar with an
   * opaque toolbar.
   *
   * @example '#008080'
   * @since 0.1.0
   */
  backgroundColor?: string;
  /**
   * The text of the close button in the toolbar.
   *
   * @default 'Close'
   * @since 0.1.0
   */
  closeButtonText?: string;
  /**
   * Whether or not the toolbar should be shown.
   *
   * @default true
   * @since 0.3.0
   */
  show?: boolean;
  /**
   * Whether or not the back and forward navigation buttons should be shown
   * in the toolbar.
   *
   * @default false
   * @since 0.1.0
   */
  showNavigationButtons?: boolean;
  /**
   * Whether or not the current URL should be displayed in the toolbar
   * instead of the title.
   *
   * @default false
   * @since 0.1.0
   */
  showUrl?: boolean;
  /**
   * The text color of the toolbar as a hex color code.
   *
   * @example '#FFFFFF'
   * @since 0.3.0
   */
  textColor?: string;
  /**
   * The fixed title to display in the toolbar.
   *
   * If not set, the title of the current web page is displayed.
   *
   * @since 0.1.0
   */
  title?: string;
}

/**
 * @since 0.1.0
 */
export interface ExecuteScriptOptions {
  /**
   * The JavaScript code to execute in the web view.
   *
   * @example 'document.title'
   * @since 0.1.0
   */
  script: string;
}

/**
 * @since 0.1.0
 */
export interface ExecuteScriptResult {
  /**
   * The result of the script execution serialized as a JSON string.
   *
   * If the script does not return a JSON-serializable value, `null` is
   * returned.
   *
   * @example '"Capawesome"'
   * @since 0.1.0
   */
  result: string | null;
}

/**
 * @since 0.1.0
 */
export interface PostMessageOptions {
  /**
   * The message data to post to the web view.
   *
   * Must be a JSON-serializable object.
   *
   * @example { name: 'Capawesome' }
   * @since 0.1.0
   */
  data: { [key: string]: unknown };
}

/**
 * @since 0.2.0
 */
export interface ClearCookiesOptions {
  /**
   * The URL to clear the cookies for.
   *
   * If not provided, all cookies are cleared.
   *
   * @example 'https://capawesome.io'
   * @since 0.2.0
   */
  url?: string;
}

/**
 * @since 0.1.0
 */
export interface GetCookiesOptions {
  /**
   * The URL to get the cookies for.
   *
   * @example 'https://capawesome.io'
   * @since 0.1.0
   */
  url: string;
}

/**
 * @since 0.1.0
 */
export interface GetCookiesResult {
  /**
   * The cookies for the URL as a map of cookie names to values.
   *
   * @since 0.1.0
   */
  cookies: { [key: string]: string };
}

/**
 * @since 0.1.0
 */
export interface BrowserMessageReceivedEvent {
  /**
   * The message data posted by the web page.
   *
   * @since 0.1.0
   */
  data: unknown;
}

/**
 * @since 0.1.0
 */
export interface BrowserNavigationCompletedEvent {
  /**
   * The URL of the page that was navigated to.
   *
   * @example 'https://capawesome.io'
   * @since 0.1.0
   */
  url: string;
}

/**
 * @since 0.1.0
 */
export interface BrowserUrlChangedEvent {
  /**
   * The new URL of the web view.
   *
   * @example 'https://capawesome.io'
   * @since 0.1.0
   */
  url: string;
}

/**
 * The data store mode of the web view.
 *
 * @since 0.3.0
 */
export enum DataStoreMode {
  /**
   * The web view uses a non-persistent data store. Cookies and web storage
   * are discarded when the web view is closed.
   *
   * @since 0.3.0
   */
  Isolated = 'ISOLATED',
  /**
   * The web view uses the app-global data store which is shared with other
   * web views.
   *
   * @since 0.3.0
   */
  Shared = 'SHARED',
}

/**
 * @since 0.1.0
 */
export enum ErrorCode {
  /**
   * No app was found on the device that can open the URL.
   *
   * @since 0.1.0
   */
  BrowserNotFound = 'BROWSER_NOT_FOUND',
  /**
   * No browser is currently open.
   *
   * @since 0.1.0
   */
  NoBrowserOpen = 'NO_BROWSER_OPEN',
}

/**
 * The style of the dismiss button in the toolbar of the system browser on
 * iOS. The system decides whether a style is shown as text or as an icon.
 *
 * @since 0.3.0
 */
export enum IosDismissButtonStyle {
  /**
   * A "Cancel" button.
   *
   * @since 0.3.0
   */
  Cancel = 'CANCEL',
  /**
   * A "Close" button.
   *
   * @since 0.3.0
   */
  Close = 'CLOSE',
  /**
   * A "Done" button.
   *
   * @since 0.3.0
   */
  Done = 'DONE',
}
