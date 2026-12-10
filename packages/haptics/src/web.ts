import { WebPlugin } from '@capacitor/core';

import type {
  HapticEvent,
  HapticsPlugin,
  ImpactOptions,
  IsAvailableResult,
  NotificationOptions,
  PerformAndroidHapticFeedbackOptions,
  PlayAndroidCompositionOptions,
  PlayPatternOptions,
  VibrateOptions,
} from './definitions';
import { ImpactStyle, NotificationType } from './definitions';

export class HapticsWeb extends WebPlugin implements HapticsPlugin {
  private static readonly defaultVibrateDuration = 300;
  private static readonly errorEventsMissing = 'events must be provided.';
  private static readonly errorUnavailable =
    'This method is not available on this device.';
  private static readonly transientEventDuration = 30;

  async impact(options?: ImpactOptions): Promise<void> {
    if (!this.isVibrationSupported()) {
      throw this.unavailable(HapticsWeb.errorUnavailable);
    }
    const style = options?.style ?? ImpactStyle.Medium;
    navigator.vibrate(this.getDurationForImpactStyle(style));
  }

  async isAvailable(): Promise<IsAvailableResult> {
    const isAvailable = this.isVibrationSupported();
    return { isAvailable, available: isAvailable };
  }

  async notification(options?: NotificationOptions): Promise<void> {
    if (!this.isVibrationSupported()) {
      throw this.unavailable(HapticsWeb.errorUnavailable);
    }
    const type = options?.type ?? NotificationType.Success;
    navigator.vibrate(this.getPatternForNotificationType(type));
  }

  async performAndroidHapticFeedback(
    _options: PerformAndroidHapticFeedbackOptions,
  ): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  async playAndroidComposition(
    _options: PlayAndroidCompositionOptions,
  ): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  async playPattern(options: PlayPatternOptions): Promise<void> {
    if (!this.isVibrationSupported()) {
      throw this.unavailable(HapticsWeb.errorUnavailable);
    }
    const events = options.events;
    if (!events || events.length === 0) {
      throw new Error(HapticsWeb.errorEventsMissing);
    }
    navigator.vibrate(this.createPatternFromEvents(events));
  }

  async selectionChanged(): Promise<void> {
    if (!this.isVibrationSupported()) {
      throw this.unavailable(HapticsWeb.errorUnavailable);
    }
  }

  async selectionEnd(): Promise<void> {
    if (!this.isVibrationSupported()) {
      throw this.unavailable(HapticsWeb.errorUnavailable);
    }
  }

  async selectionStart(): Promise<void> {
    if (!this.isVibrationSupported()) {
      throw this.unavailable(HapticsWeb.errorUnavailable);
    }
  }

  async vibrate(options?: VibrateOptions): Promise<void> {
    if (!this.isVibrationSupported()) {
      throw this.unavailable(HapticsWeb.errorUnavailable);
    }
    navigator.vibrate(options?.duration ?? HapticsWeb.defaultVibrateDuration);
  }

  private createPatternFromEvents(events: HapticEvent[]): number[] {
    const sortedEvents = [...events].sort((a, b) => a.time - b.time);
    const pattern: number[] = [];
    let currentTime = 0;
    for (const event of sortedEvents) {
      const startTime = Math.max(Math.round(event.time), currentTime);
      const pause = startTime - currentTime;
      const duration = event.duration
        ? Math.round(event.duration)
        : HapticsWeb.transientEventDuration;
      if (pattern.length === 0) {
        if (pause > 0) {
          pattern.push(0, pause);
        }
      } else {
        pattern.push(pause);
      }
      pattern.push(duration);
      currentTime = startTime + duration;
    }
    return pattern;
  }

  private getDurationForImpactStyle(style: ImpactStyle): number {
    switch (style) {
      case ImpactStyle.Heavy:
        return 60;
      case ImpactStyle.Light:
        return 20;
      case ImpactStyle.Rigid:
        return 25;
      case ImpactStyle.Soft:
        return 50;
      default:
        return 40;
    }
  }

  private getPatternForNotificationType(type: NotificationType): number[] {
    switch (type) {
      case NotificationType.Error:
        return [40, 60, 40, 60, 60];
      case NotificationType.Warning:
        return [60, 100, 60];
      default:
        return [40, 80, 60];
    }
  }

  private isVibrationSupported(): boolean {
    return typeof navigator !== 'undefined' && 'vibrate' in navigator;
  }
}
